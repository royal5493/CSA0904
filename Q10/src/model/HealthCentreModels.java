package model;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.Objects;

public class HealthCentreModels {

    public interface Notifiable {
        void notifyPatient(String msg);
        default void sendTokenAlert(String name, int token) {
            notifyPatient("Hello " + name + ", your token #" + token + " is confirmed.");
        }
    }

    public interface FeePolicy {
        BigDecimal computeFee(BigDecimal baseFee, Patient patient, Appointment appointment);
        String getPolicyName();
    }

    public static class StandardFeePolicy implements FeePolicy {
        @Override
        public BigDecimal computeFee(BigDecimal baseFee, Patient patient, Appointment appointment) {
            BigDecimal fee = baseFee;
            if (patient instanceof EmergencyPatient) {
                fee = fee.add(new BigDecimal("200.00"));
            } else if (patient.isSeniorCitizen()) {
                fee = fee.multiply(new BigDecimal("0.80"));
            }
            if (appointment instanceof TeleConsultationAppointment) {
                fee = fee.multiply(new BigDecimal("0.85")); // 15% tele-consultation reduction
            }
            return fee.setScale(2, RoundingMode.HALF_UP);
        }

        @Override
        public String getPolicyName() { return "Standard Policy"; }
    }

    // Extension for Q10 changed requirement: Subsidised fee policy for eligible patients
    public static class SubsidisedFeePolicy implements FeePolicy {
        private final BigDecimal subsidyRate; // e.g., 0.50 = 50% subsidy

        public SubsidisedFeePolicy(BigDecimal subsidyRate) {
            if (subsidyRate.compareTo(BigDecimal.ZERO) < 0 || subsidyRate.compareTo(BigDecimal.ONE) > 0) {
                throw new IllegalArgumentException("Subsidy rate must be between 0 and 1");
            }
            this.subsidyRate = subsidyRate;
        }

        @Override
        public BigDecimal computeFee(BigDecimal baseFee, Patient patient, Appointment appointment) {
            BigDecimal standard = new StandardFeePolicy().computeFee(baseFee, patient, appointment);
            if (patient.isSubsidyEligible()) {
                return standard.multiply(BigDecimal.ONE.subtract(subsidyRate)).setScale(2, RoundingMode.HALF_UP);
            }
            return standard;
        }

        @Override
        public String getPolicyName() { return "Subsidised Policy (" + subsidyRate.multiply(new BigDecimal("100")).intValue() + "% off eligible)"; }
    }

    public static abstract class Patient implements Notifiable {
        private final String patientId;
        private final String name;
        private final int age;
        private final String contact;
        private final boolean subsidyEligible;

        protected Patient(String patientId, String name, int age, String contact, boolean subsidyEligible) {
            if (patientId == null || patientId.isBlank()) throw new IllegalArgumentException("Patient ID cannot be blank");
            if (name == null || name.isBlank()) throw new IllegalArgumentException("Patient name cannot be blank");
            if (age < 0 || age > 120) throw new IllegalArgumentException("Age must be 0..120");
            this.patientId = patientId.trim();
            this.name = name.trim();
            this.age = age;
            this.contact = (contact == null || contact.isBlank()) ? "N/A" : contact.trim();
            this.subsidyEligible = subsidyEligible;
        }

        public String getPatientId() { return patientId; }
        public String getName() { return name; }
        public int getAge() { return age; }
        public boolean isSeniorCitizen() { return age >= 60; }
        public boolean isSubsidyEligible() { return subsidyEligible; }

        public abstract int calculatePriority();
        public abstract String getCategory();

        @Override
        public void notifyPatient(String msg) {
            System.out.println("  [Notify " + contact + "] " + msg);
        }

        @Override
        public boolean equals(Object o) {
            return (o instanceof Patient p) && Objects.equals(patientId, p.patientId);
        }

        @Override
        public int hashCode() { return Objects.hash(patientId); }
    }

    public static class WalkInPatient extends Patient {
        public WalkInPatient(String id, String name, int age, String contact, boolean subsidyEligible) {
            super(id, name, age, contact, subsidyEligible);
        }
        @Override public int calculatePriority() { return isSeniorCitizen() ? 2 : 3; }
        @Override public String getCategory() { return "Walk-In"; }
    }

    public static class AppointmentPatient extends Patient {
        public AppointmentPatient(String id, String name, int age, String contact, boolean subsidyEligible) {
            super(id, name, age, contact, subsidyEligible);
        }
        @Override public int calculatePriority() { return isSeniorCitizen() ? 1 : 2; }
        @Override public String getCategory() { return "Appointment"; }
    }

    public static class EmergencyPatient extends Patient {
        private final String triageCode;
        public EmergencyPatient(String id, String name, int age, String contact, boolean subsidyEligible, String triageCode) {
            super(id, name, age, contact, subsidyEligible);
            this.triageCode = triageCode;
        }
        @Override public int calculatePriority() { return 0; }
        @Override public String getCategory() { return "Emergency(" + triageCode + ")"; }
    }

    public static class Doctor {
        private final String doctorId;
        private final String name;
        private final String specialisation;
        private final BigDecimal consultationFee;

        public Doctor(String doctorId, String name, String specialisation, BigDecimal consultationFee) {
            if (doctorId == null || doctorId.isBlank()) throw new IllegalArgumentException("Doctor ID cannot be blank");
            if (consultationFee == null || consultationFee.compareTo(BigDecimal.ZERO) < 0) {
                throw new IllegalArgumentException("Consultation fee cannot be negative");
            }
            this.doctorId = doctorId.trim();
            this.name = name.trim();
            this.specialisation = specialisation.trim();
            this.consultationFee = consultationFee;
        }

        public String getDoctorId() { return doctorId; }
        public String getName() { return name; }
        public String getSpecialisation() { return specialisation; }
        public BigDecimal getConsultationFee() { return consultationFee; }
    }

    public static class Appointment {
        private final String appointmentId;
        private final Patient patient;
        private final Doctor doctor;
        private final LocalDateTime slotTime;
        private final int tokenNumber;

        public Appointment(String appointmentId, Patient patient, Doctor doctor, LocalDateTime slotTime, int tokenNumber) {
            if (patient == null || doctor == null || slotTime == null) throw new IllegalArgumentException("Missing appointment fields");
            this.appointmentId = appointmentId;
            this.patient = patient;
            this.doctor = doctor;
            this.slotTime = slotTime;
            this.tokenNumber = tokenNumber;
        }

        public String getAppointmentId() { return appointmentId; }
        public Patient getPatient() { return patient; }
        public Doctor getDoctor() { return doctor; }
        public LocalDateTime getSlotTime() { return slotTime; }
        public int getTokenNumber() { return tokenNumber; }
        public String getMode() { return "In-Person"; }
    }

    // Extension for Q10 changed requirement: Tele-Consultation Appointment
    public static class TeleConsultationAppointment extends Appointment {
        private final String meetingLink;
        private final String platform;

        public TeleConsultationAppointment(String appointmentId, Patient patient, Doctor doctor,
                                           LocalDateTime slotTime, int tokenNumber, String platform, String meetingLink) {
            super(appointmentId, patient, doctor, slotTime, tokenNumber);
            if (meetingLink == null || !meetingLink.startsWith("https://")) {
                throw new IllegalArgumentException("Tele-consultation requires a valid HTTPS meeting link");
            }
            this.platform = platform;
            this.meetingLink = meetingLink;
        }

        public String getMeetingLink() { return meetingLink; }
        public String getPlatform() { return platform; }
        @Override public String getMode() { return "Tele-Consultation (" + platform + ")"; }
    }

    public static class Bill {
        private final String billId;
        private final Appointment appointment;
        private final BigDecimal finalAmount;
        private final String policyApplied;

        public Bill(String billId, Appointment appointment, FeePolicy policy) {
            this.billId = billId;
            this.appointment = appointment;
            this.finalAmount = policy.computeFee(appointment.getDoctor().getConsultationFee(), appointment.getPatient(), appointment);
            this.policyApplied = policy.getPolicyName();
        }

        public BigDecimal getFinalAmount() { return finalAmount; }

        @Override
        public String toString() {
            return String.format("%s | Token #%d | %s [%s] | %s | Mode: %s | Policy: %s | Net: Rs.%s",
                    billId, appointment.getTokenNumber(), appointment.getPatient().getName(),
                    appointment.getPatient().getCategory(), appointment.getDoctor().getName(),
                    appointment.getMode(), policyApplied, finalAmount);
        }
    }
}

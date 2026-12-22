package model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class ValidatedPatient {
    private final String patientId;
    private String name;
    private int age;

    public ValidatedPatient(String patientId, String name, int age) {
        if (patientId == null || patientId.isBlank()) throw new IllegalArgumentException("Patient ID cannot be blank");
        this.patientId = patientId.trim();
        setName(name);
        setAge(age);
    }

    public String getPatientId() { return patientId; }
    public String getName() { return name; }
    public int getAge() { return age; }

    public void setName(String name) {
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Name cannot be blank");
        this.name = name.trim();
    }

    public void setAge(int age) {
        if (age < 0 || age > 120) throw new IllegalArgumentException("Invalid age: " + age + " (allowed: 0..120)");
        this.age = age;
    }

    public static class ValidatedDoctor {
        private final String doctorId;
        private String name;
        private BigDecimal fee;

        public ValidatedDoctor(String doctorId, String name, BigDecimal fee) {
            if (doctorId == null || doctorId.isBlank()) throw new IllegalArgumentException("Doctor ID cannot be blank");
            this.doctorId = doctorId.trim();
            this.name = name;
            setFee(fee);
        }

        public String getDoctorId() { return doctorId; }
        public String getName() { return name; }
        public BigDecimal getFee() { return fee; }

        public void setFee(BigDecimal fee) {
            if (fee == null || fee.compareTo(BigDecimal.ZERO) < 0) {
                throw new IllegalArgumentException("Consultation fee cannot be negative: " + fee);
            }
            this.fee = fee;
        }
    }

    public static class ValidatedAppointment {
        private final String appointmentId;
        private final ValidatedPatient patient;
        private final ValidatedDoctor doctor;
        private final LocalDateTime slot;

        public ValidatedAppointment(String appointmentId, ValidatedPatient patient, ValidatedDoctor doctor, LocalDateTime slot) {
            if (appointmentId == null || appointmentId.isBlank()) throw new IllegalArgumentException("Appointment ID cannot be blank");
            if (patient == null || doctor == null || slot == null) throw new IllegalArgumentException("Null appointment fields not allowed");
            this.appointmentId = appointmentId;
            this.patient = patient;
            this.doctor = doctor;
            this.slot = slot;
        }

        public String getAppointmentId() { return appointmentId; }
        public ValidatedPatient getPatient() { return patient; }
        public ValidatedDoctor getDoctor() { return doctor; }
        public LocalDateTime getSlot() { return slot; }
    }
}

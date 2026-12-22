package service;

import model.HealthCentreModels.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;

public class HealthCentreService {
    private static int tokenCounter = 0;
    private int billCounter = 0;

    private final List<Patient> registeredPatients = new ArrayList<>();
    private final List<Appointment> appointments = new ArrayList<>();
    private final PriorityQueue<Appointment> waitingQueue = new PriorityQueue<>(
            Comparator.comparingInt((Appointment a) -> a.getPatient().calculatePriority())
                    .thenComparingInt(Appointment::getTokenNumber)
    );
    private final List<Bill> bills = new ArrayList<>();
    private FeePolicy activeFeePolicy = new StandardFeePolicy();

    public void setFeePolicy(FeePolicy policy) {
        if (policy == null) throw new IllegalArgumentException("FeePolicy cannot be null");
        this.activeFeePolicy = policy;
    }

    public void registerPatient(Patient p) {
        if (registeredPatients.contains(p)) {
            throw new IllegalArgumentException("Duplicate patient ID: " + p.getPatientId());
        }
        registeredPatients.add(p);
    }

    public Appointment bookInPerson(String apptId, Patient p, Doctor d, LocalDateTime slot) {
        checkConflict(d, slot);
        int token = ++tokenCounter;
        Appointment appt = new Appointment(apptId, p, d, slot, token);
        appointments.add(appt);
        waitingQueue.offer(appt);
        p.sendTokenAlert(p.getName(), token);
        return appt;
    }

    public TeleConsultationAppointment bookTeleConsultation(String apptId, Patient p, Doctor d,
                                                            LocalDateTime slot, String platform, String url) {
        checkConflict(d, slot);
        int token = ++tokenCounter;
        TeleConsultationAppointment appt = new TeleConsultationAppointment(apptId, p, d, slot, token, platform, url);
        appointments.add(appt);
        waitingQueue.offer(appt);
        p.notifyPatient("Tele-consultation token #" + token + " confirmed on " + platform + ": " + url);
        return appt;
    }

    private void checkConflict(Doctor d, LocalDateTime slot) {
        for (Appointment a : appointments) {
            if (a.getDoctor().getDoctorId().equals(d.getDoctorId()) && a.getSlotTime().equals(slot)) {
                throw new IllegalStateException("Slot conflict: " + d.getName() + " is already booked at " + slot);
            }
        }
    }

    public Appointment serveNextPatient() {
        return waitingQueue.poll();
    }

    public Bill generateBill(Appointment appt) {
        Bill bill = new Bill("BILL-" + (++billCounter), appt, activeFeePolicy);
        bills.add(bill);
        return bill;
    }

    public void printDailySummary() {
        BigDecimal totalRevenue = BigDecimal.ZERO;
        for (Bill b : bills) totalRevenue = totalRevenue.add(b.getFinalAmount());
        System.out.println("\n=== DAILY HEALTH-CENTRE SUMMARY ===");
        System.out.println("Registered Patients : " + registeredPatients.size());
        System.out.println("Total Appointments  : " + appointments.size());
        System.out.println("Bills Generated     : " + bills.size());
        System.out.println("Total Revenue       : Rs." + totalRevenue);
    }
}

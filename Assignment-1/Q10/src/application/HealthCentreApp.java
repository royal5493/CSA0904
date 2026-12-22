package application;

import model.HealthCentreModels.*;
import service.HealthCentreService;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class HealthCentreApp {
    public static void main(String[] args) {
        HealthCentreService service = new HealthCentreService();
        Doctor drGeneral = new Doctor("DOC-01", "Dr. Kavitha", "General Medicine", new BigDecimal("300.00"));
        Doctor drCardio = new Doctor("DOC-02", "Dr. Arvind", "Cardiology", new BigDecimal("500.00"));

        System.out.println("=== PHASE 1: STANDARD SYSTEM TEST CASES ===");
        Patient p1 = new WalkInPatient("PAT-001", "Karthik", 32, "9876543210", false);
        Patient p2 = new AppointmentPatient("PAT-002", "Lakshmi", 60, "9876543211", true); // boundary age=60
        Patient p3 = new EmergencyPatient("PAT-003", "Ramesh", 48, "9876543212", false, "RED");

        service.registerPatient(p1);
        service.registerPatient(p2);
        service.registerPatient(p3);

        LocalDateTime t1 = LocalDateTime.of(2026, 12, 23, 9, 0);
        LocalDateTime t2 = LocalDateTime.of(2026, 12, 23, 9, 30);

        Appointment a1 = service.bookInPerson("APT-01", p1, drGeneral, t1);
        Appointment a2 = service.bookInPerson("APT-02", p2, drGeneral, t2);
        Appointment a3 = service.bookInPerson("APT-03", p3, drCardio, t1);

        System.out.println("\n=== QUEUE DISPATCH ORDER (Priority -> Token) ===");
        Appointment next;
        while ((next = service.serveNextPatient()) != null) {
            Bill b = service.generateBill(next);
            System.out.println("Served -> " + b);
        }

        System.out.println("\n=== PHASE 2: EXTENSION (TELE-CONSULTATION + 50% SUBSIDISED FEE POLICY) ===");
        service.setFeePolicy(new SubsidisedFeePolicy(new BigDecimal("0.50")));
        Patient p4 = new AppointmentPatient("PAT-004", "Meenakshi", 65, "9876543213", true);
        service.registerPatient(p4);
        TeleConsultationAppointment tele = service.bookTeleConsultation(
                "APT-04", p4, drCardio, t2, "VStudy-TeleMed", "https://telemed.saveetha.edu/room/404");
        Bill bTele = service.generateBill(service.serveNextPatient());
        System.out.println("Served -> " + bTele);

        System.out.println("\n=== PHASE 3: INVALID & BOUNDARY INPUT VERIFICATION ===");
        try {
            new WalkInPatient("", "BadId", 25, "999", false);
        } catch (IllegalArgumentException e) {
            System.out.println("[PASS] Blank ID rejected: " + e.getMessage());
        }
        try {
            new WalkInPatient("PAT-099", "BadAge", 125, "999", false);
        } catch (IllegalArgumentException e) {
            System.out.println("[PASS] Age > 120 rejected: " + e.getMessage());
        }
        try {
            service.bookInPerson("APT-DUP", p1, drGeneral, t1);
        } catch (IllegalStateException e) {
            System.out.println("[PASS] Slot conflict rejected: " + e.getMessage());
        }
        try {
            service.bookTeleConsultation("APT-BADURL", p4, drGeneral, LocalDateTime.of(2026, 12, 23, 11, 0), "Zoom", "http://insecure");
        } catch (IllegalArgumentException e) {
            System.out.println("[PASS] Non-HTTPS tele-link rejected: " + e.getMessage());
        }

        service.printDailySummary();
    }
}

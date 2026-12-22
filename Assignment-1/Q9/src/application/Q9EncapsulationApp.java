package application;

import model.ValidatedPatient;
import model.ValidatedPatient.ValidatedDoctor;
import service.AppointmentService;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Q9EncapsulationApp {
    public static void main(String[] args) {
        AppointmentService service = new AppointmentService();
        ValidatedPatient p1 = new ValidatedPatient("PAT-001", "Senthil", 42);
        ValidatedDoctor d1 = new ValidatedDoctor("DOC-001", "Dr. Priya", new BigDecimal("350.00"));
        LocalDateTime slot = LocalDateTime.of(2026, 12, 24, 10, 0);

        service.book("APT-001", p1, d1, slot);
        System.out.println("Booked APT-001 successfully. Total bookings: " + service.getBooked().size());

        // Test rejections
        String[] tests = {"blank ID", "invalid age", "negative fee", "conflicting slot"};
        for (String test : tests) {
            try {
                switch (test) {
                    case "blank ID" -> new ValidatedPatient("   ", "Test", 30);
                    case "invalid age" -> p1.setAge(-5);
                    case "negative fee" -> d1.setFee(new BigDecimal("-100"));
                    case "conflicting slot" -> service.book("APT-002", p1, d1, slot);
                }
            } catch (RuntimeException ex) {
                System.out.println("[REJECTED - " + test + "] " + ex.getMessage());
            }
        }
    }
}

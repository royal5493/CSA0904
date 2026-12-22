import java.math.BigDecimal;
import java.time.LocalDateTime;

public class DataRepresentationDemo {
    public static void main(String[] args) {
        String patientId = "PAT-2026-001";
        byte age = 68;
        LocalDateTime appointmentTime = LocalDateTime.of(2026, 12, 23, 10, 30);
        int tokenNumber = 101;
        BigDecimal consultationFee = new BigDecimal("250.00");
        boolean isPaid = true;

        String[] doctors = {"Dr. Kavitha (General)", "Dr. Arvind (Cardiology)", "Dr. Meena (Pediatrics)"};
        // Jagged array: each doctor has a different number of available slots
        String[][] doctorSlots = {
            {"09:00", "09:30", "10:00", "10:30"},
            {"10:00", "11:00"},
            {"09:15", "09:45", "10:15"}
        };

        // Jagged waiting list per doctor
        String[][] waitingLists = {
            {"PAT-2026-001", "PAT-2026-004"},
            {"PAT-2026-002"},
            {"PAT-2026-003", "PAT-2026-005", "PAT-2026-006"}
        };

        System.out.println("=== Sample Patient Record ===");
        System.out.printf("ID: %s | Age: %d | Slot: %s | Token: %d | Fee: Rs.%s | Paid: %b%n",
                patientId, age, appointmentTime, tokenNumber, consultationFee, isPaid);

        System.out.println("\n=== Jagged Array: Doctor Schedules & Waiting Lists ===");
        for (int i = 0; i < doctors.length; i++) {
            System.out.print(doctors[i] + " -> Slots: [");
            for (int j = 0; j < doctorSlots[i].length; j++) {
                System.out.print(doctorSlots[i][j] + (j < doctorSlots[i].length - 1 ? ", " : ""));
            }
            System.out.print("] | Waiting (" + waitingLists[i].length + "): ");
            System.out.println(String.join(", ", waitingLists[i]));
        }

        // Precision risk demonstration
        double d1 = 0.1, d2 = 0.2;
        System.out.println("\n=== Precision Risk Demonstration ===");
        System.out.println("double 0.1 + 0.2 = " + (d1 + d2));
        System.out.println("BigDecimal 0.1 + 0.2 = " + new BigDecimal("0.1").add(new BigDecimal("0.2")));
    }
}

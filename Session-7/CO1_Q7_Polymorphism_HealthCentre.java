/**
 * CSA0904 - Programming in Java | Session 7 - Assignment 1 CO1 Task 7
 * Topic: Method Overriding & Runtime Polymorphism (Dynamic Method Dispatch)
 * Domain: Community Health-Centre Appointment and Queue Management System
 */

class Patient {
    protected String tokenId;
    protected String name;
    protected int age;
    protected double baseConsultationFee;

    public Patient(String tokenId, String name, int age, double baseConsultationFee) {
        this.tokenId = tokenId;
        this.name = name;
        this.age = age;
        this.baseConsultationFee = baseConsultationFee;
    }

    public double calculateFee() {
        return baseConsultationFee;
    }

    public int getPriorityLevel() {
        return 3; // Standard priority (1 = Highest, 3 = Normal)
    }

    public String getCategory() {
        return "General Patient";
    }

    public void dispatchSummary() {
        System.out.printf("Token: %-6s | %-20s | Age: %2d | Category: %-15s | Priority: P%d | Fee: Rs.%.2f%n",
                tokenId, name, age, getCategory(), getPriorityLevel(), calculateFee());
    }
}

class WalkInPatient extends Patient {
    private double registrationSurcharge;

    public WalkInPatient(String tokenId, String name, int age, double baseFee, double registrationSurcharge) {
        super(tokenId, name, age, baseFee);
        this.registrationSurcharge = registrationSurcharge;
    }

    @Override
    public double calculateFee() {
        return baseConsultationFee + registrationSurcharge;
    }

    @Override
    public int getPriorityLevel() {
        return 3; // Standard FIFO queue
    }

    @Override
    public String getCategory() {
        return "Walk-In";
    }
}

class SeniorCitizenPatient extends Patient {
    private double discountRate; // e.g., 0.30 for 30% concession

    public SeniorCitizenPatient(String tokenId, String name, int age, double baseFee, double discountRate) {
        super(tokenId, name, age, baseFee);
        this.discountRate = discountRate;
    }

    @Override
    public double calculateFee() {
        return baseConsultationFee * (1.0 - discountRate);
    }

    @Override
    public int getPriorityLevel() {
        return 2; // Priority queue ahead of regular walk-ins
    }

    @Override
    public String getCategory() {
        return "Senior Citizen";
    }
}

class EmergencyPatient extends Patient {
    private double triageCharge;

    public EmergencyPatient(String tokenId, String name, int age, double baseFee, double triageCharge) {
        super(tokenId, name, age, baseFee);
        this.triageCharge = triageCharge;
    }

    @Override
    public double calculateFee() {
        return baseConsultationFee + triageCharge;
    }

    @Override
    public int getPriorityLevel() {
        return 1; // Immediate dispatch
    }

    @Override
    public String getCategory() {
        return "Emergency";
    }
}

public class CO1_Q7_Polymorphism_HealthCentre {
    public static void main(String[] args) {
        System.out.println("=== CO1 Q7: Community Health-Centre Polymorphic Queue Dispatch ===");

        // Base-class reference array holding different subclass objects on the Heap
        Patient[] queue = {
            new WalkInPatient("OPD-01", "Arun Kumar", 29, 200.00, 50.00),
            new SeniorCitizenPatient("OPD-02", "Lakshmi Devi", 68, 200.00, 0.30),
            new EmergencyPatient("EMG-01", "Karthik Rao", 45, 200.00, 350.00),
            new WalkInPatient("OPD-03", "Meena S", 34, 200.00, 50.00),
            new SeniorCitizenPatient("OPD-04", "Subramanian V", 72, 200.00, 0.30)
        };

        // Sort by priority level (P1 -> P2 -> P3) preserving relative order (stable bubble sort)
        for (int i = 0; i < queue.length - 1; i++) {
            for (int j = 0; j < queue.length - 1 - i; j++) {
                if (queue[j].getPriorityLevel() > queue[j + 1].getPriorityLevel()) {
                    Patient temp = queue[j];
                    queue[j] = queue[j + 1];
                    queue[j + 1] = temp;
                }
            }
        }

        System.out.println("\nDispatched Queue Order (Dynamic Method Dispatch):");
        double totalRevenue = 0.0;
        for (Patient p : queue) {
            p.dispatchSummary();          // Runtime polymorphism resolves subclass overrides
            totalRevenue += p.calculateFee();
        }
        System.out.printf("%nTotal Consultation Revenue Collected: Rs.%.2f%n", totalRevenue);
    }
}

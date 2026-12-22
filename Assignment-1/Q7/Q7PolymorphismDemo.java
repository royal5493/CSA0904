import java.util.Objects;

class PolyPatient {
    protected final String patientId;
    protected String name;
    protected int age;

    public PolyPatient(String patientId, String name, int age) {
        this.patientId = patientId;
        this.name = name;
        this.age = age;
    }

    // Final method: core ID format cannot be altered by subclasses
    public final String getPatientId() { return patientId; }

    // Overridden method for runtime polymorphism
    public double calculateFee(double baseFee) {
        return age >= 60 ? baseFee * 0.80 : baseFee;
    }

    // Compile-time overloading
    public double calculateFee(double baseFee, double labCharges) {
        return calculateFee(baseFee) + labCharges;
    }

    public int calculatePriority() { return age >= 60 ? 2 : 3; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof PolyPatient)) return false;
        PolyPatient that = (PolyPatient) o;
        return Objects.equals(patientId, that.patientId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(patientId);
    }
}

class PolyEmergencyPatient extends PolyPatient {
    public PolyEmergencyPatient(String patientId, String name, int age) {
        super(patientId, name, age);
    }

    @Override
    public double calculateFee(double baseFee) {
        return baseFee + 200.0; // Emergency triage surcharge
    }

    @Override
    public int calculatePriority() { return 0; }
}

class PolyAppointmentPatient extends PolyPatient {
    public PolyAppointmentPatient(String patientId, String name, int age) {
        super(patientId, name, age);
    }

    @Override
    public double calculateFee(double baseFee) {
        double discounted = super.calculateFee(baseFee);
        return discounted * 0.95; // 5% pre-booking incentive
    }

    @Override
    public int calculatePriority() { return age >= 60 ? 1 : 2; }
}

public class Q7PolymorphismDemo {
    public static void main(String[] args) {
        PolyPatient[] patients = {
            new PolyPatient("PAT-01", "Arun", 32),
            new PolyAppointmentPatient("PAT-02", "Vasantha", 66),
            new PolyEmergencyPatient("PAT-03", "Deepak", 40)
        };

        System.out.println("=== Runtime Polymorphism (Parent-Type Array) ===");
        for (PolyPatient p : patients) {
            System.out.printf("%s (%s) -> Priority: %d | Fee (base 300): Rs.%.2f | Fee+Lab(150): Rs.%.2f%n",
                    p.name, p.getClass().getSimpleName(), p.calculatePriority(),
                    p.calculateFee(300.0), p.calculateFee(300.0, 150.0));
        }

        PolyPatient dup = new PolyPatient("PAT-01", "Arun Duplicate", 32);
        System.out.println("\nequals() check (same ID PAT-01): " + patients[0].equals(dup));
        System.out.println("hashCode() match: " + (patients[0].hashCode() == dup.hashCode()));
    }
}

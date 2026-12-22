abstract class BasePatient {
    protected String id;
    protected String name;
    protected int age;

    public BasePatient(String id, String name, int age) {
        System.out.println("  [BasePatient constructor] Initializing " + name);
        this.id = id;
        this.name = name;
        this.age = age;
    }

    public abstract int getPriorityLevel();
    public abstract String getCategory();
}

class WalkInPatient extends BasePatient {
    private String arrivalTime;

    public WalkInPatient(String id, String name, int age, String arrivalTime) {
        super(id, name, age);
        System.out.println("  [WalkInPatient constructor] Arrival: " + arrivalTime);
        this.arrivalTime = arrivalTime;
    }

    @Override
    public int getPriorityLevel() { return age >= 60 ? 2 : 3; }

    @Override
    public String getCategory() { return "Walk-In (" + arrivalTime + ")"; }
}

class AppointmentPatient extends BasePatient {
    private String bookedSlot;

    public AppointmentPatient(String id, String name, int age, String bookedSlot) {
        super(id, name, age);
        System.out.println("  [AppointmentPatient constructor] Slot: " + bookedSlot);
        this.bookedSlot = bookedSlot;
    }

    @Override
    public int getPriorityLevel() { return age >= 60 ? 1 : 2; }

    @Override
    public String getCategory() { return "Appointment (" + bookedSlot + ")"; }
}

class EmergencyPatient extends BasePatient {
    private String triageCode;

    public EmergencyPatient(String id, String name, int age, String triageCode) {
        super(id, name, age);
        System.out.println("  [EmergencyPatient constructor] Triage: " + triageCode);
        this.triageCode = triageCode;
    }

    @Override
    public int getPriorityLevel() { return 0; } // Highest priority

    @Override
    public String getCategory() { return "Emergency [" + triageCode + "]"; }
}

public class Q6InheritanceDemo {
    public static void main(String[] args) {
        System.out.println("Creating WalkInPatient:");
        BasePatient p1 = new WalkInPatient("P1", "Karthik", 34, "09:10");
        System.out.println("Creating AppointmentPatient:");
        BasePatient p2 = new AppointmentPatient("P2", "Sarada", 67, "09:30");
        System.out.println("Creating EmergencyPatient:");
        BasePatient p3 = new EmergencyPatient("P3", "Vijay", 45, "RED-CHEST-PAIN");

        BasePatient[] queue = {p1, p2, p3};
        System.out.println("\n=== Patient Hierarchy Summary ===");
        for (BasePatient p : queue) {
            System.out.printf("%s | %s | Priority=%d%n", p.name, p.getCategory(), p.getPriorityLevel());
        }
    }
}

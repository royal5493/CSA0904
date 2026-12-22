interface Notifiable {
    void sendNotification(String message);

    default void sendReminder(String patientName, String slot) {
        sendNotification("Reminder for " + patientName + ": Your visit is scheduled at " + slot);
    }

    static boolean isValidContact(String contact) {
        return contact != null && contact.matches("\\d{10}");
    }
}

interface Payable {
    double computePayableAmount(double baseFee);
}

interface QueueEligible {
    int getQueuePriority();
}

abstract class AbstractPatient implements Notifiable, Payable, QueueEligible {
    protected String id;
    protected String name;
    protected int age;
    protected String contact;

    public AbstractPatient(String id, String name, int age, String contact) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.contact = contact;
    }

    public abstract String getVisitMode();
}

class RegisteredAppointmentPatient extends AbstractPatient {
    public RegisteredAppointmentPatient(String id, String name, int age, String contact) {
        super(id, name, age, contact);
    }

    @Override
    public String getVisitMode() { return "Scheduled Appointment"; }

    @Override
    public void sendNotification(String message) {
        System.out.println("[SMS to " + contact + "] " + message);
    }

    @Override
    public double computePayableAmount(double baseFee) {
        return age >= 60 ? baseFee * 0.80 : baseFee;
    }

    @Override
    public int getQueuePriority() { return age >= 60 ? 1 : 2; }
}

public class Q8AbstractionDemo {
    public static void main(String[] args) {
        System.out.println("Contact valid (9876543210): " + Notifiable.isValidContact("9876543210"));
        RegisteredAppointmentPatient p = new RegisteredAppointmentPatient("PAT-88", "Radha", 64, "9876543210");
        p.sendReminder(p.name, "10:00 AM");
        System.out.printf("Mode: %s | Priority: %d | Payable: Rs.%.2f%n",
                p.getVisitMode(), p.getQueuePriority(), p.computePayableAmount(400.0));
    }
}

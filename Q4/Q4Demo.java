import java.math.BigDecimal;
import java.time.LocalDateTime;

class Person {
    protected String id;
    protected String name;

    public Person(String id, String name) {
        if (id == null || id.isBlank()) throw new IllegalArgumentException("ID cannot be blank");
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Name cannot be blank");
        this.id = id.trim();
        this.name = name.trim();
    }
}

class Patient extends Person {
    private int age;
    private String phone;

    public Patient(String id, String name, int age) {
        this(id, name, age, "N/A");
    }

    public Patient(String id, String name, int age, String phone) {
        super(id, name);
        if (age < 0 || age > 120) throw new IllegalArgumentException("Age must be between 0 and 120");
        this.age = age;
        this.phone = (phone == null || phone.isBlank()) ? "N/A" : phone.trim();
    }

    public boolean isSeniorCitizen() { return age >= 60; }
    public String getId() { return id; }
    public String getName() { return name; }
    public int getAge() { return age; }

    @Override
    public String toString() {
        return String.format("Patient[%s, %s, age=%d, phone=%s]", id, name, age, phone);
    }
}

class Doctor extends Person {
    private String specialisation;
    private BigDecimal consultationFee;

    public Doctor(String id, String name, String specialisation, BigDecimal consultationFee) {
        super(id, name);
        if (consultationFee == null || consultationFee.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Consultation fee cannot be negative");
        }
        this.specialisation = specialisation;
        this.consultationFee = consultationFee;
    }

    public String getName() { return name; }
    public String getSpecialisation() { return specialisation; }
    public BigDecimal getConsultationFee() { return consultationFee; }
}

class Appointment {
    private String appointmentId;
    private Patient patient;
    private Doctor doctor;
    private LocalDateTime slotTime;
    private int tokenNumber;

    public Appointment(String appointmentId, Patient patient, Doctor doctor, LocalDateTime slotTime, int tokenNumber) {
        if (patient == null || doctor == null || slotTime == null) {
            throw new IllegalArgumentException("Patient, doctor, and slot time are required");
        }
        if (tokenNumber <= 0) throw new IllegalArgumentException("Token must be positive");
        this.appointmentId = appointmentId;
        this.patient = patient;
        this.doctor = doctor;
        this.slotTime = slotTime;
        this.tokenNumber = tokenNumber;
    }

    public Patient getPatient() { return patient; }
    public Doctor getDoctor() { return doctor; }
    public String getSummary() {
        return String.format("Appt[%s | Token #%d | %s with %s (%s) at %s]",
                appointmentId, tokenNumber, patient.getName(), doctor.getName(), doctor.getSpecialisation(), slotTime);
    }
}

class Bill {
    private String billId;
    private Appointment appointment;
    private BigDecimal baseFee;
    private BigDecimal discount;
    private BigDecimal netAmount;
    private boolean paid;

    public Bill(String billId, Appointment appointment) {
        this.billId = billId;
        this.appointment = appointment;
        this.baseFee = appointment.getDoctor().getConsultationFee();
        this.discount = appointment.getPatient().isSeniorCitizen()
                ? baseFee.multiply(new BigDecimal("0.20"))
                : BigDecimal.ZERO;
        this.netAmount = baseFee.subtract(discount);
        this.paid = false;
    }

    public void markPaid() { this.paid = true; }

    @Override
    public String toString() {
        return String.format("Bill[%s | Patient=%s | Base=Rs.%s | Discount=Rs.%s | Net=Rs.%s | Paid=%b]",
                billId, appointment.getPatient().getName(), baseFee, discount, netAmount, paid);
    }
}

public class Q4Demo {
    public static void main(String[] args) {
        Patient p1 = new Patient("PAT-101", "Ramesh Kumar", 65, "9876543210");
        Patient p2 = new Patient("PAT-102", "Anitha Devi", 29); // overloaded constructor
        Doctor d1 = new Doctor("DOC-01", "Dr. Kavitha", "General Medicine", new BigDecimal("300.00"));

        Appointment a1 = new Appointment("APT-001", p1, d1, LocalDateTime.of(2026, 12, 23, 9, 30), 1);
        Bill b1 = new Bill("BILL-001", a1);
        b1.markPaid();

        System.out.println(p1);
        System.out.println(p2);
        System.out.println(a1.getSummary());
        System.out.println(b1);
    }
}

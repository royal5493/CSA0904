/**
 * CSA0904 - Programming in Java | Session 8 - Assignment 1 CO1 Task 8
 * Topic: Abstraction & Interfaces
 * Domain: Community Health-Centre Appointment and Queue Management System
 */

interface Billable {
    double computeBill();
    String billingBreakdown();
}

interface Prioritizable {
    int triagePriority(); // 1 = Critical, 2 = High, 3 = Routine
    String triageLabel();
}

abstract class ConsultationService implements Billable, Prioritizable {
    protected String serviceCode;
    protected String patientName;
    protected double baseFee;

    public ConsultationService(String serviceCode, String patientName, double baseFee) {
        this.serviceCode = serviceCode;
        this.patientName = patientName;
        this.baseFee = baseFee;
    }

    public abstract String assignDoctorRoom();

    public void printReceipt() {
        System.out.printf("[%s] Patient: %-16s | Room: %-18s | Triage: P%d (%-8s) | Bill: Rs.%.2f (%s)%n",
                serviceCode, patientName, assignDoctorRoom(),
                triagePriority(), triageLabel(), computeBill(), billingBreakdown());
    }
}

class GeneralOPD extends ConsultationService {
    private boolean hasHealthCard;

    public GeneralOPD(String serviceCode, String patientName, boolean hasHealthCard) {
        super(serviceCode, patientName, 150.00);
        this.hasHealthCard = hasHealthCard;
    }

    @Override
    public String assignDoctorRoom() {
        return "OPD Room 101";
    }

    @Override
    public double computeBill() {
        return hasHealthCard ? baseFee * 0.80 : baseFee;
    }

    @Override
    public String billingBreakdown() {
        return hasHealthCard ? "Base Rs.150 - 20% Card" : "Standard OPD Base";
    }

    @Override
    public int triagePriority() {
        return 3;
    }

    @Override
    public String triageLabel() {
        return "Routine";
    }
}

class SpecialistConsult extends ConsultationService {
    private String specialty;
    private double labFee;

    public SpecialistConsult(String serviceCode, String patientName, String specialty, double labFee) {
        super(serviceCode, patientName, 400.00);
        this.specialty = specialty;
        this.labFee = labFee;
    }

    @Override
    public String assignDoctorRoom() {
        return specialty + " Suite 204";
    }

    @Override
    public double computeBill() {
        return baseFee + labFee;
    }

    @Override
    public String billingBreakdown() {
        return String.format("Base Rs.400 + Lab Rs.%.0f", labFee);
    }

    @Override
    public int triagePriority() {
        return 2;
    }

    @Override
    public String triageLabel() {
        return "High";
    }
}

class EmergencyCare extends ConsultationService {
    private double traumaCharge;

    public EmergencyCare(String serviceCode, String patientName, double traumaCharge) {
        super(serviceCode, patientName, 500.00);
        this.traumaCharge = traumaCharge;
    }

    @Override
    public String assignDoctorRoom() {
        return "ER Bay 01 (STAT)";
    }

    @Override
    public double computeBill() {
        return baseFee + traumaCharge;
    }

    @Override
    public String billingBreakdown() {
        return String.format("ER Base Rs.500 + Trauma Rs.%.0f", traumaCharge);
    }

    @Override
    public int triagePriority() {
        return 1;
    }

    @Override
    public String triageLabel() {
        return "Critical";
    }
}

public class CO1_Q8_Abstraction_HealthCentre {
    public static void main(String[] args) {
        System.out.println("=== CO1 Q8: Community Health-Centre Abstraction & Interfaces ===");

        ConsultationService[] services = {
            new GeneralOPD("SRV-101", "Divya Nair", true),
            new SpecialistConsult("SRV-102", "Ramesh Babu", "Cardiology", 250.00),
            new EmergencyCare("SRV-103", "Suresh Kumar", 450.00),
            new GeneralOPD("SRV-104", "Ananya R", false)
        };

        // Sort by triagePriority (1 -> 2 -> 3)
        for (int i = 0; i < services.length - 1; i++) {
            for (int j = 0; j < services.length - 1 - i; j++) {
                if (services[j].triagePriority() > services[j + 1].triagePriority()) {
                    ConsultationService tmp = services[j];
                    services[j] = services[j + 1];
                    services[j + 1] = tmp;
                }
            }
        }

        System.out.println("\nTriage-Ordered Consultation Receipts:");
        double totalBilling = 0.0;
        for (ConsultationService s : services) {
            s.printReceipt();
            totalBilling += s.computeBill();
        }
        System.out.printf("%nTotal Health-Centre Billing: Rs.%.2f%n", totalBilling);
    }
}

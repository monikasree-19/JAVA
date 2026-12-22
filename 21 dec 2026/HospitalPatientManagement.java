abstract class Patient {

    final int patientId;
    String patientName;

    Patient(int patientId, String patientName) {
        this.patientId = patientId;
        this.patientName = patientName;
    }

    abstract double calculateTreatmentCharge();

    void displayDetails() {
        System.out.println("Patient ID: " + patientId);
        System.out.println("Patient Name: " + patientName);
        System.out.println("Treatment Charge: "
                + calculateTreatmentCharge());
    }
}

class Inpatient extends Patient {

    double roomCharge;
    double treatmentCost;

    Inpatient(int id, String name, double roomCharge,
              double treatmentCost) {

        super(id, name);
        this.roomCharge = roomCharge;
        this.treatmentCost = treatmentCost;
    }

    @Override
    double calculateTreatmentCharge() {
        return roomCharge + treatmentCost;
    }
}

class Outpatient extends Patient {

    double consultationFee;
    double medicineCost;

    Outpatient(int id, String name, double consultationFee,
               double medicineCost) {

        super(id, name);
        this.consultationFee = consultationFee;
        this.medicineCost = medicineCost;
    }

    @Override
    double calculateTreatmentCharge() {
        return consultationFee + medicineCost;
    }
}

public class HospitalPatientManagement {

    public static void main(String[] args) {

        Inpatient inpatient =
                new Inpatient(101, "Rahul", 3000, 5000);

        Outpatient outpatient =
                new Outpatient(102, "Priya", 500, 1000);

        System.out.println("Inpatient Details");
        inpatient.displayDetails();

        System.out.println();

        System.out.println("Outpatient Details");
        outpatient.displayDetails();
    }
}
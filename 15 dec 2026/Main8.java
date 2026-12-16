import java.util.ArrayList;

class Staff {

    int id;
    String name;
    double salary;

    // Parameterized constructor
    Staff(int id, String name, double salary) {

        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    // Salary calculation method
    double calculateSalary() {

        return salary;
    }

    void display() {

        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Basic Salary: " + salary);
    }
}

class Doctor extends Staff {

    String specialization;
    double consultationFee;
    int patientsSeen;

    Doctor(int id, String name, double salary,
           String specialization, double consultationFee,
           int patientsSeen) {

        super(id, name, salary);

        this.specialization = specialization;
        this.consultationFee = consultationFee;
        this.patientsSeen = patientsSeen;
    }

    // Overriding salary calculation
    double calculateSalary() {

        return salary + (consultationFee * patientsSeen);
    }

    void display() {

        super.display();

        System.out.println("Specialization: " + specialization);
        System.out.println("Consultation Fee: " + consultationFee);
        System.out.println("Patients Seen: " + patientsSeen);
        System.out.println("Total Salary: " + calculateSalary());
    }
}

class Nurse extends Staff {

    String shift;
    int wardNumber;
    double nightAllowance;

    Nurse(int id, String name, double salary,
          String shift, int wardNumber, double nightAllowance) {

        super(id, name, salary);

        this.shift = shift;
        this.wardNumber = wardNumber;
        this.nightAllowance = nightAllowance;
    }

    // Overriding salary calculation
    double calculateSalary() {

        if (shift.equalsIgnoreCase("Night")) {
            return salary + nightAllowance;
        }

        return salary;
    }

    void display() {

        super.display();

        System.out.println("Shift: " + shift);
        System.out.println("Ward Number: " + wardNumber);
        System.out.println("Night Allowance: " + nightAllowance);
        System.out.println("Total Salary: " + calculateSalary());
    }
}

class Technician extends Staff {

    String labName;
    String certifications;
    double certificationBonus;

    Technician(int id, String name, double salary,
               String labName, String certifications,
               double certificationBonus) {

        super(id, name, salary);

        this.labName = labName;
        this.certifications = certifications;
        this.certificationBonus = certificationBonus;
    }

    // Overriding salary calculation
    double calculateSalary() {

        return salary + certificationBonus;
    }

    void display() {

        super.display();

        System.out.println("Lab Name: " + labName);
        System.out.println("Certifications: " + certifications);
        System.out.println("Certification Bonus: " + certificationBonus);
        System.out.println("Total Salary: " + calculateSalary());
    }
}

public class Main8 {

    public static void main(String[] args) {

        // Creating ArrayList
        ArrayList<Staff> staffList = new ArrayList<>();

        // Adding different staff objects
        staffList.add(new Doctor(
                101, "Arun", 50000,
                "Cardiology", 500, 20
        ));

        staffList.add(new Nurse(
                102, "Bala", 30000,
                "Night", 5, 3000
        ));

        staffList.add(new Technician(
                103, "Kiran", 25000,
                "Blood Lab", "DMLT", 2000
        ));

        // Display payroll report
        System.out.println("===== HOSPITAL PAYROLL REPORT =====");

        for (Staff s : staffList) {

            System.out.println("\n-------------------------");

            s.display();
        }
    }
}
abstract class Employee {

    int employeeId;
    String employeeName;
    final String policyCode;

    int presentDays;
    int absentDays;

    Employee(int employeeId, String employeeName,
             String policyCode) {

        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.policyCode = policyCode;
    }

    void recordAttendance(int presentDays, int absentDays) {
        this.presentDays = presentDays;
        this.absentDays = absentDays;
    }

    abstract double calculateSalaryDeduction();

    void generateReport() {

        System.out.println("Employee ID: " + employeeId);
        System.out.println("Employee Name: " + employeeName);
        System.out.println("Policy Code: " + policyCode);
        System.out.println("Present Days: " + presentDays);
        System.out.println("Absent Days: " + absentDays);

        System.out.println("Salary Deduction: "
                + calculateSalaryDeduction());
    }
}

class PermanentEmployee extends Employee {

    double dailySalary;

    PermanentEmployee(int id, String name,
                      String policy, double dailySalary) {

        super(id, name, policy);
        this.dailySalary = dailySalary;
    }

    @Override
    double calculateSalaryDeduction() {
        return absentDays * dailySalary;
    }
}

class ContractEmployee extends Employee {

    double dailySalary;

    ContractEmployee(int id, String name,
                     String policy, double dailySalary) {

        super(id, name, policy);
        this.dailySalary = dailySalary;
    }

    @Override
    double calculateSalaryDeduction() {
        return absentDays * dailySalary * 1.5;
    }
}

public class EmployeeAttendanceSystem {

    public static void main(String[] args) {

        PermanentEmployee permanent =
                new PermanentEmployee(
                        101, "Arun", "P101", 1000);

        ContractEmployee contract =
                new ContractEmployee(
                        102, "Priya", "C102", 800);

        permanent.recordAttendance(25, 5);

        contract.recordAttendance(27, 3);

        System.out.println("Permanent Employee Report");
        permanent.generateReport();

        System.out.println();

        System.out.println("Contract Employee Report");
        contract.generateReport();
    }
}
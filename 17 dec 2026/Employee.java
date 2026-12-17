class Employee {

    int employeeId;
    String name;
    double salary;

    static int nextId = 1001;
    static int totalEmployees = 0;

    Employee(String n, double s) {
        employeeId = nextId++;
        name = n;
        salary = s;
        totalEmployees++;
    }

    void displayDetails() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Employee Name: " + name);
        System.out.println("Employee Salary: " + salary);
        System.out.println();
    }

    static void displayTotalEmployees() {
        System.out.println("Total Employees: " + totalEmployees);
    }

    public static void main(String[] args) {

        Employee e1 = new Employee("Arun", 25000);
        Employee e2 = new Employee("Priya", 30000);
        Employee e3 = new Employee("Kavin", 35000);
        Employee e4 = new Employee("Divya", 40000);
        Employee e5 = new Employee("Rahul", 45000);

        e1.displayDetails();
        e2.displayDetails();
        e3.displayDetails();
        e4.displayDetails();
        e5.displayDetails();

        Employee.displayTotalEmployees();
    }
}
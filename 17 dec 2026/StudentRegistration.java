class StudentRegistration {

    int studentId;
    String name;

    static int totalStudents = 0;

    StudentRegistration(int id, String n) {
        studentId = id;
        name = n;
        totalStudents++;
    }

    void displayDetails() {
        System.out.println("Student ID: " + studentId);
        System.out.println("Student Name: " + name);
        System.out.println();
    }

    static void displayTotalStudents() {
        System.out.println("Total Students: " + totalStudents);
    }

    public static void main(String[] args) {

        StudentRegistration s1 = new StudentRegistration(101, "Arun");
        StudentRegistration s2 = new StudentRegistration(102, "Priya");
        StudentRegistration s3 = new StudentRegistration(103, "Kavin");
        StudentRegistration s4 = new StudentRegistration(104, "Divya");

        s1.displayDetails();
        s2.displayDetails();
        s3.displayDetails();
        s4.displayDetails();

        StudentRegistration.displayTotalStudents();
    }
}
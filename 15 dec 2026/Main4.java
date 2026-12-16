class Person {

    String name;
    int age;

    // Parameterized constructor
    Person(String name, int age) {

        this.name = name;
        this.age = age;

        System.out.println("Person constructor");
    }

    void display() {

        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

class Student extends Person {

    int rollNo;
    String department;

    // Parameterized constructor
    Student(String name, int age, int rollNo, String department) {

        super(name, age);

        this.rollNo = rollNo;
        this.department = department;

        System.out.println("Student constructor");
    }

    void display() {

        super.display();

        System.out.println("Roll Number: " + rollNo);
        System.out.println("Department: " + department);
    }
}

class GraduateStudent extends Student {

    double cgpa;
    String thesisTitle;

    // Parameterized constructor
    GraduateStudent(String name, int age, int rollNo,
                    String department, double cgpa, String thesisTitle) {

        super(name, age, rollNo, department);

        this.cgpa = cgpa;
        this.thesisTitle = thesisTitle;

        System.out.println("GraduateStudent constructor");
    }

    // Calculate result
    String calculateResult() {

        if (cgpa >= 8.5) {
            return "Distinction";
        }
        else if (cgpa >= 7) {
            return "First Class";
        }
        else {
            return "Pass";
        }
    }

    void display() {

        super.display();

        System.out.println("CGPA: " + cgpa);
        System.out.println("Thesis Title: " + thesisTitle);
        System.out.println("Result: " + calculateResult());
    }
}

public class Main4 {

    public static void main(String[] args) {

        GraduateStudent s1 = new GraduateStudent(
                "Arun", 23, 101, "CSE", 9.2, "Artificial Intelligence"
        );

        GraduateStudent s2 = new GraduateStudent(
                "Bala", 24, 102, "IT", 7.5, "Cloud
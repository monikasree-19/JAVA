class Institution {

    String name;
    String location;

    // Parameterized constructor
    Institution(String name, String location) {

        this.name = name;
        this.location = location;

        System.out.println("Institution constructor executed");
    }

    void display() {

        System.out.println("Institution Name: " + name);
        System.out.println("Location: " + location);
    }

    void cleanup() {

        System.out.println("Institution cleanup executed");
    }
}

class College extends Institution {

    String affiliatedUniversity;
    int departments;

    // Parameterized constructor
    College(String name, String location,
            String affiliatedUniversity, int departments) {

        super(name, location);

        this.affiliatedUniversity = affiliatedUniversity;
        this.departments = departments;

        System.out.println("College constructor executed");
    }

    void display() {

        super.display();

        System.out.println("Affiliated University: " + affiliatedUniversity);
        System.out.println("Number of Departments: " + departments);
    }

    void cleanup() {

        System.out.println("College cleanup executed");
        super.cleanup();
    }
}

class Department extends College {

    String deptName;
    String hod;

    // Parameterized constructor
    Department(String name, String location,
               String affiliatedUniversity, int departments,
               String deptName, String hod) {

        super(name, location, affiliatedUniversity, departments);

        this.deptName = deptName;
        this.hod = hod;

        System.out.println("Department constructor executed");
    }

    void display() {

        super.display();

        System.out.println("Department Name: " + deptName);
        System.out.println("HOD: " + hod);
    }

    void cleanup() {

        System.out.println("Department cleanup executed");
        super.cleanup();
    }
}

public class Main6 {

    public static void main(String[] args) {

        System.out.println("--- Creating Department Object ---");

        Department d1 = new Department(
                "ABC University",
                "Coimbatore",
                "Anna University",
                8,
                "Computer Science",
                "Dr. Kumar"
        );

        System.out.println("\n--- Department Details ---");

        d1.display();

        System.out.println("\n--- Cleanup Process ---");

        d1.cleanup();

        
    }
}
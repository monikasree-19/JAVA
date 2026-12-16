class Vehicle {

    String registrationNumber;
    String brand;
    double rentPerDay;

    // Default constructor
    Vehicle() {
        System.out.println("Vehicle default constructor");
    }

    // Parameterized constructor
    Vehicle(String registrationNumber, String brand, double rentPerDay) {

        this.registrationNumber = registrationNumber;
        this.brand = brand;
        this.rentPerDay = rentPerDay;

        System.out.println("Vehicle parameterized constructor");
    }

    // Copy constructor
    Vehicle(Vehicle v) {

        this.registrationNumber = v.registrationNumber;
        this.brand = v.brand;
        this.rentPerDay = v.rentPerDay;

        System.out.println("Vehicle copy constructor");
    }

    void display() {

        System.out.println("Registration Number: " + registrationNumber);
        System.out.println("Brand: " + brand);
        System.out.println("Rent Per Day: " + rentPerDay);
    }
}

class Car extends Vehicle {

    int seats;
    boolean ac;

    // Default constructor
    Car() {
        System.out.println("Car default constructor");
    }

    // Parameterized constructor
    Car(String registrationNumber, String brand, double rentPerDay,
        int seats, boolean ac) {

        super(registrationNumber, brand, rentPerDay);

        this.seats = seats;
        this.ac = ac;

        System.out.println("Car parameterized constructor");
    }

    // Copy constructor
    Car(Car c) {

        super(c);

        this.seats = c.seats;
        this.ac = c.ac;

        System.out.println("Car copy constructor");
    }

    // Calculate rent
    double calculateRent(int days) {

        double rent = rentPerDay * days;

        if (ac) {
            rent = rent + (rent * 10 / 100);
        }

        return rent;
    }

    void display() {

        super.display();

        System.out.println("Number of Seats: " + seats);
        System.out.println("AC: " + ac);
    }
}

public class Main3 {

    public static void main(String[] args) {

        // Fully specified car
        System.out.println("\n--- Fully Specified Car ---");

        Car c1 = new Car("TN01AB1234", "BMW", 3000, 5, true);

        c1.display();

        System.out.println("Rent for 3 days: " + c1.calculateRent(3));


        // Placeholder car
        System.out.println("\n--- Placeholder Car ---");

        Car c2 = new Car();

        c2.display();


        // Copy of existing car
        System.out.println("\n--- Copied Car ---");

        Car c3 = new Car(c1);

        c3.display();

        System.out.println("Rent for 2 days: " + c3.calculateRent(2));
    }
}



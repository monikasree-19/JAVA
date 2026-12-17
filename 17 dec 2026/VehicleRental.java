class VehicleRental {

    String registrationNumber;
    String vehicleType;

    static int totalVehicles = 0;

    VehicleRental(String number, String type) {

        registrationNumber = number;
        vehicleType = type;

        totalVehicles++;
    }

    void displayDetails() {

        System.out.println("Registration Number: " + registrationNumber);
        System.out.println("Vehicle Type: " + vehicleType);
        System.out.println();
    }

    static void displayTotalVehicles() {

        System.out.println("Total Registered Vehicles: " + totalVehicles);
    }

    static void compareCategory(VehicleRental v1, VehicleRental v2) {

        if (v1.vehicleType.equals(v2.vehicleType)) {
            System.out.println("Both vehicles belong to the same category.");
        } else {
            System.out.println("Both vehicles belong to different categories.");
        }
    }

    public static void main(String[] args) {

        VehicleRental v1 = new VehicleRental("TN01AB1234", "Car");
        VehicleRental v2 = new VehicleRental("TN02CD5678", "Bike");
        VehicleRental v3 = new VehicleRental("TN03EF9012", "Car");
        VehicleRental v4 = new VehicleRental("TN04GH3456", "Bus");

        v1.displayDetails();
        v2.displayDetails();
        v3.displayDetails();
        v4.displayDetails();

        displayTotalVehicles();

        System.out.println();

        compareCategory(v1, v3);

        compareCategory(v1, v2);
    }
}
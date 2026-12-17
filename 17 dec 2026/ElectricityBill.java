class ElectricityBill {

    int consumerNumber;
    double units;

    static double pricePerUnit = 5.50;

    ElectricityBill(int number, double u) {
        consumerNumber = number;
        units = u;
    }

    static void setPricePerUnit(double price) {
        pricePerUnit = price;
    }

    static double calculateBill(double units) {
        return units * pricePerUnit;
    }

    void displayBill() {
        System.out.println("Consumer Number: " + consumerNumber);
        System.out.println("Units Consumed: " + units);
        System.out.println("Bill Amount: Rs. " + calculateBill(units));
        System.out.println();
    }

    public static void main(String[] args) {

        ElectricityBill c1 = new ElectricityBill(101, 100);
        ElectricityBill c2 = new ElectricityBill(102, 200);
        ElectricityBill c3 = new ElectricityBill(103, 300);

        System.out.println("Initial Price Per Unit: Rs. " + pricePerUnit);

        c1.displayBill();
        c2.displayBill();
        c3.displayBill();

        ElectricityBill.setPricePerUnit(7.00);

        System.out.println("Updated Price Per Unit: Rs. " + pricePerUnit);

        c1.displayBill();
        c2.displayBill();
        c3.displayBill();

        System.out.println("Bill for 150 units: Rs. "
                + ElectricityBill.calculateBill(150));
    }
}
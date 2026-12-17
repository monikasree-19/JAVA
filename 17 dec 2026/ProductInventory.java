class ProductInventory {

    int productId;
    String productName;
    double price;

    static double taxPercentage;

    // Static block
    static {
        taxPercentage = 18.0;

        System.out.println("Inventory Management System Loaded");
        System.out.println("Initial Tax: " + taxPercentage + "%");
        System.out.println();
    }

    // Constructor
    ProductInventory(int id, String name, double p) {

        productId = id;
        productName = name;
        price = p;
    }

    // Static method to update tax
    static void setTaxPercentage(double tax) {

        taxPercentage = tax;
    }

    // Static method to calculate final price
    static double calculateFinalPrice(double price) {

        double taxAmount = price * taxPercentage / 100;

        return price + taxAmount;
    }

    // Non-static method
    void displayDetails() {

        System.out.println("Product ID: " + productId);
        System.out.println("Product Name: " + productName);
        System.out.println("Product Price: Rs. " + price);

        System.out.println("Final Price: Rs. "
                + calculateFinalPrice(price));

        System.out.println();
    }

    public static void main(String[] args) {

        ProductInventory p1 =
                new ProductInventory(101, "Laptop", 50000);

        ProductInventory p2 =
                new ProductInventory(102, "Mobile", 20000);

        ProductInventory p3 =
                new ProductInventory(103, "Headphones", 5000);

        System.out.println("Products Before Tax Revision");

        p1.displayDetails();
        p2.displayDetails();
        p3.displayDetails();

        // Update tax percentage
        ProductInventory.setTaxPercentage(12.0);

        System.out.println("Updated Tax: " + taxPercentage + "%");
        System.out.println();

        System.out.println("Products After Tax Revision");

        p1.displayDetails();
        p2.displayDetails();
        p3.displayDetails();

        // Calculate without creating an object
        System.out.println("Final Price for Rs. 10000: Rs. "
                + ProductInventory.calculateFinalPrice(10000));
    }
}
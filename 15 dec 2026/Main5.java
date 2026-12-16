class Product {

    int id;
    String name;
    double price;

    // Parameterized constructor
    Product(int id, String name, double price) {

        this.id = id;
        this.name = name;
        this.price = price;
    }

    // Returns original product price
    double finalPrice() {

        return price;
    }

    void display() {

        System.out.println("Product ID: " + id);
        System.out.println("Product Name: " + name);
        System.out.println("Price: " + price);
    }
}

class ElectronicProduct extends Product {

    int warrantyMonths;
    String brand;

    // Parameterized constructor
    ElectronicProduct(int id, String name, double price,
                      int warrantyMonths, String brand) {

        super(id, name, price);

        this.warrantyMonths = warrantyMonths;
        this.brand = brand;
    }

    // Add 18% GST
    double finalPrice() {

        return super.finalPrice() * 1.18;
    }

    void display() {

        super.display();

        System.out.println("Warranty: " + warrantyMonths + " months");
        System.out.println("Brand: " + brand);
    }
}

class Smartphone extends ElectronicProduct {

    int ram;
    int storage;
    int battery;

    double exchangeDiscount;

    // Parameterized constructor
    Smartphone(int id, String name, double price,
               int warrantyMonths, String brand,
               int ram, int storage, int battery,
               double exchangeDiscount) {

        super(id, name, price, warrantyMonths, brand);

        this.ram = ram;
        this.storage = storage;
        this.battery = battery;
        this.exchangeDiscount = exchangeDiscount;
    }

    // Apply exchange discount
    double finalPrice() {

        return super.finalPrice() - exchangeDiscount;
    }

    void display() {

        super.display();

        System.out.println("RAM: " + ram + " GB");
        System.out.println("Storage: " + storage + " GB");
        System.out.println("Battery: " + battery + " mAh");
    }
}

public class Main5 {

    public static void main(String[] args) {

        Smartphone s1 = new Smartphone(
                101,
                "Galaxy S24",
                30000,
                12,
                "Samsung",
                8,
                128,
                5000,
                3000
        );

        System.out.println("--- Smartphone Details ---");

        s1.display();

        System.out.println("\n--- Price Calculation ---");

        System.out.println("Original Price: " + s1.price);

        System.out.println("Price After GST: "
                + (s1.price * 1.18));

        System.out.println("Exchange Discount: "
                + s1.exchangeDiscount);

        System.out.println("Final Price: "
                + s1.finalPrice());
    }
}


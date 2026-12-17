class ShoppingCart {

    String customerName;
    int cartCount = 0;

    static int totalProducts = 0;

    ShoppingCart(String name) {
        customerName = name;
    }

    void addProduct(int quantity) {
        cartCount += quantity;
        totalProducts += quantity;
    }

    void displayCart() {
        System.out.println("Customer Name: " + customerName);
        System.out.println("Products in Cart: " + cartCount);
        System.out.println();
    }

    static void displayTotalProducts() {
        System.out.println("Total Products Added: " + totalProducts);
    }

    public static void main(String[] args) {

        ShoppingCart c1 = new ShoppingCart("Arun");
        ShoppingCart c2 = new ShoppingCart("Priya");
        ShoppingCart c3 = new ShoppingCart("Kavin");

        c1.addProduct(3);
        c2.addProduct(2);
        c3.addProduct(4);

        c1.displayCart();
        c2.displayCart();
        c3.displayCart();

        ShoppingCart.displayTotalProducts();
    }
}
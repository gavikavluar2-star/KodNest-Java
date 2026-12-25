package Projectpractice;

class ShoppingCart {

    String productName;
    double price;
    int quantity;

    // Parameterized Constructor
    ShoppingCart(String productName, double price, int quantity) {
        this.productName = productName;
        this.price = price;
        this.quantity = quantity;
    }

    // Method to calculate total without discount
    double calculateTotal() {
        return price * quantity;
    }

    // Method Overloading: Calculate total with discount
    double calculateTotal(double discount) {
        double total = price * quantity;
        return total - (total * discount / 100);
    }

    // Method Overloading: Calculate total with extra charges
    double calculateTotal(double discount, double deliveryCharge) {
        double total = price * quantity;
        double finalAmount = total - (total * discount / 100);
        return finalAmount + deliveryCharge;
    }

    // Method to display product details
    void displayDetails() {
        System.out.println("Product Name: " + productName);
        System.out.println("Price: " + price);
        System.out.println("Quantity: " + quantity);
        System.out.println("Total Price: " + calculateTotal());
        System.out.println("Price After 10% Discount: " + calculateTotal(10));
        System.out.println("-------------------------");
    }

    public static void main(String[] args) {

        // Creating three objects
        ShoppingCart s1 = new ShoppingCart("Laptop", 50000, 1);
        ShoppingCart s2 = new ShoppingCart("Mouse", 500, 2);
        ShoppingCart s3 = new ShoppingCart("Keyboard", 1000, 1);

        // Displaying product details
        s1.displayDetails();
        s2.displayDetails();
        s3.displayDetails();

        // Calculating final bill
        double total = s1.calculateTotal()
                + s2.calculateTotal()
                + s3.calculateTotal();

        // Calculating bill with 10% discount
        double discountTotal = s1.calculateTotal(10)
                + s2.calculateTotal(10)
                + s3.calculateTotal(10);

        // Calculating bill with discount and delivery charge
        double finalBill = s1.calculateTotal(10, 100)
                + s2.calculateTotal(10, 100)
                + s3.calculateTotal(10, 100);

        System.out.println("Total Bill: " + total);
        System.out.println("Bill After 10% Discount: " + discountTotal);
        System.out.println("Final Bill With Delivery Charges: " + finalBill);
    }
}

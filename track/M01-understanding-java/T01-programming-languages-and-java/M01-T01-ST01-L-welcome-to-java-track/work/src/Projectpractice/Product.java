package Projectpractice;

public class Product {
    int productId;
    String productName;
    double price;
    int quantity;

    Product(int productId, String productName, double price, int quantity) {
        this.productId = productId;
        this.productName = productName;
        this.price = price;
        this.quantity = quantity;
    }

    // Overloaded method 1: Calculate bill without discount
    double calculateBill() {
        return price * quantity;
    }

    // Overloaded method 2: Calculate bill with discount percentage
    double calculateBill(double discountPercent) {
        double total = calculateBill();
        if (discountPercent < 0 || discountPercent > 100) {
            System.out.println("Invalid discount percentage");
            return total;
        }
        double discountAmount = (total * discountPercent) / 100;
        return total - discountAmount;
    }

    void displayDetails(double discountPercent) {
        System.out.println("Product ID   : " + productId);
        System.out.println("Product Name : " + productName);
        System.out.println("Price        : " + price);
        System.out.println("Quantity     : " + quantity);
        System.out.println("Bill (No Discount)              : " + calculateBill());
        System.out.println("Bill (" + discountPercent + "% Discount)         : " + calculateBill(discountPercent));
        System.out.println();
    }

    public static void main(String[] args) {
        Product p1 = new Product(101, "Laptop", 55000.0, 1);
        Product p2 = new Product(102, "Wireless Mouse", 800.0, 2);
        Product p3 = new Product(103, "Keyboard", 1500.0, 3);

        System.out.println("Product Billing Details");
        System.out.println("-----------------------------");

        p1.displayDetails(10);
        p2.displayDetails(5);
        p3.displayDetails(15);

        double totalCostWithoutDiscount = p1.calculateBill() + p2.calculateBill() + p3.calculateBill();
        double totalCostWithDiscount = p1.calculateBill(10) + p2.calculateBill(5) + p3.calculateBill(15);

        System.out.println("-----------------------------");
        System.out.println("Total Cost (Without Discount) : " + totalCostWithoutDiscount);
        System.out.println("Total Cost (With Discount)    : " + totalCostWithDiscount);
    }
}

package Level1Practice;

public class Product {
    String ProductName;
    int productId;
    double price;
    int quantity;

    void calculateBill() {
        double totalBill = price * quantity;

        System.out.println("Billing System");
        System.out.println();
        System.out.println("Product Name: " + ProductName);
        System.out.println("Product Id: " + productId);
        System.out.println("Product Price: " + price);
        System.out.println("Product Quantity: " + quantity);
        System.out.println("Total Bill: " + totalBill);
    }

    public static void main(String[] args) {
        Product p1 = new Product();
        Product p2 = new Product();

        p1.ProductName = "Laptop";
        p1.productId = 101;
        p1.price = 25000.0;
        p1.quantity = 3;

        p1.calculateBill();
    }
}

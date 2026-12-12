package Level2;

public class Product {
    String productName;
    double price;

    void setProductDetails(String productName, double price) {
        this.productName = productName;
        this.price = price;
    }

    void displayDetails() {
        System.out.println("Product Details");
        System.out.println("------------------");
        System.out.println("Product Name: " + productName);
        System.out.println("Price: " + price);
    }

    public static void main(String[] args) {
        Product p1 = new Product();

        p1.setProductDetails("Laptop", 2000.59);
        p1.displayDetails();

    }

}

package Projectpractice;

public class Car {
    String brand;
    String model;
    double price;
    int year;

    // Constructor 1: brand and model (default price and year)
    Car(String brand, String model) {
        this.brand = brand;
        this.model = model;
        this.price = 0.0;
        this.year = 2025;
    }

    // Constructor 2: all four details (Constructor Overloading)
    Car(String brand, String model, double price, int year) {
        this.brand = brand;
        this.model = model;
        this.price = price;
        this.year = year;
    }

    // Method to display car details
    void displayDetails() {
        System.out.println("Car Details");
        System.out.println("-----------------------------");
        System.out.println("Brand              : " + brand);
        System.out.println("Model              : " + model);
        System.out.println("Price              : " + price);
        System.out.println("Manufacturing Year : " + year);
    }

    // Method to calculate price after discount
    double calculateDiscountedPrice(double discountPercent) {
        if (discountPercent < 0 || discountPercent > 100) {
            System.out.println("Invalid discount percentage");
            return price;
        }
        double discountAmount = (price * discountPercent) / 100;
        return price - discountAmount;
    }

    public static void main(String[] args) {
        // Object 1 using 2-parameter constructor
        Car c1 = new Car("Maruti Suzuki", "Swift");
        c1.price = 750000.0;
        c1.displayDetails();
        System.out.println("Price After 10% Discount: " + c1.calculateDiscountedPrice(10));
        System.out.println();

        // Object 2 using 4-parameter constructor
        Car c2 = new Car("Hyundai", "Creta", 1500000.0, 2024);
        c2.displayDetails();
        System.out.println("Price After 15% Discount: " + c2.calculateDiscountedPrice(15));
    }
}

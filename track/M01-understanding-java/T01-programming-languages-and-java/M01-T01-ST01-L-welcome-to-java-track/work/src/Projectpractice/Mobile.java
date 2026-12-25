package Projectpractice;

public class Mobile {
    String brand;
    String model;
    int ram;
    double price;

    Mobile(String brand, String model, int ram, double price) {
        this.brand = brand;
        this.model = model;
        this.ram = ram;
        this.price = price;
    }

    void displayDetails() {
        System.out.println("Mobile Information");
        System.out.println("-----------------------");
        System.out.println();
        System.out.println("Brand Name: " + brand);
        System.out.println("Model: " + model);
        System.out.println("RAM: " + ram + "GB");
        System.out.println("Price: " + price);
        System.out.println();
    }

    public static void main(String[] args) {
        Mobile m1 = new Mobile("Apple", "Pro", 256, 149000.00);
        Mobile m2 = new Mobile("Redmi", "Note 17", 256, 40000.00);

        m1.displayDetails();
        m2.displayDetails();

    }

}

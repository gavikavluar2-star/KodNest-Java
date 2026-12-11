package Level1Practice;

public class Mobile {
    String mobileBrand;
    String modelName;
    double price;

    void displayDetails() {

        System.out.println("Mobile Information");
        System.out.println("Mobile Brand: " + mobileBrand);
        System.out.println("Model Name: " + modelName);
        System.out.println("Mobile Price: " + price);
    }

    public static void main(String[] args) {
        Mobile m1 = new Mobile();

        m1.mobileBrand = "Apple";
        m1.modelName = "iPhone 18Pro MAX";
        m1.price = 189999.00;

        m1.displayDetails();
    }

}

package Level1Practice;

public class car {
    String brandName;
    String modelName;
    String colour;
    double price;

    void displayCarDetails() {
        System.out.println("Car Details");
        System.out.println();
        System.out.println("Brand Name: " + brandName);
        System.out.println("Model Name: " + modelName);
        System.out.println("Colour: " + colour);
        System.out.println("Price: " + price);
    }

    public static void main(String[] args) {
        car c1 = new car();

        c1.brandName = "BMW";
        c1.modelName = "X3";
        c1.colour = "White";
        c1.price = 3000000.00;

        c1.displayCarDetails();
    }

}

package Level2;

public class Hotel {
    String customerName;
    int roomNumber;
    int numberOfDays;
    double pricePerDays;

    void setDetails(String customerName, int roomNumber, int numberOfDays, double pricePerDays) {
        this.customerName = customerName;
        this.roomNumber = roomNumber;
        this.numberOfDays = numberOfDays;
        this.pricePerDays = pricePerDays;
    }

    public double calculateBill() {
        return numberOfDays * pricePerDays;
    }

    void displayDetails() {
        System.out.println("Hotel Bill System");
        System.out.println("Customer Name: " + customerName);
        System.out.println("Room Number: " + roomNumber);
        System.out.println("Number of Days: " + numberOfDays);
        System.out.println("Price Per Day: " + pricePerDays);
        System.out.println("Total Bill: " + calculateBill());
    }

    public static void main(String[] args) {
        Hotel c1 = new Hotel();

        c1.setDetails("Gavi", 26, 7, 3000.00);
        c1.displayDetails();
    }
}

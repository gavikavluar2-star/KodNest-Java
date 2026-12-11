package Level1Practice;

public class electrcity {
    String consumerName;
    long meterNumber;
    double numberOfUnits;

    void CalculateTotalBill() {
        double totalBill = numberOfUnits * 7;

        System.out.println("Electrcity Bill");
        System.out.println("Coustomer Name: " + consumerName);
        System.out.println("Meter Number: " + meterNumber);
        System.out.println("Number of Units: " + numberOfUnits);
        System.out.println("Total Bill: " + totalBill);
    }

    public static void main(String[] args) {
        electrcity e1 = new electrcity();

        e1.consumerName = "Gavi";
        e1.meterNumber = 54654;
        e1.numberOfUnits = 56;

        e1.CalculateTotalBill();
    }

}

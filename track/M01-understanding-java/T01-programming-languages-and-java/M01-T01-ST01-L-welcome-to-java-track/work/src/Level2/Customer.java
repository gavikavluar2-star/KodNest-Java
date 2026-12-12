package Level2;

public class Customer {
    String customerName;
    String emailId;
    long phoneNumber;

    void setDetails(String customerName, String emailId, long phoneNumber) {
        this.customerName = customerName;
        this.emailId = emailId;
        this.phoneNumber = phoneNumber;
    }

    void displayDetails() {
        System.out.println("Customer Details");
        System.out.println("------------------------");
        System.out.println("Customer Name: " + customerName);
        System.out.println("Email Id: " + emailId);
        System.out.println("Phone Number: " + phoneNumber);
    }

    public static void main(String[] args) {
        Customer c1 = new Customer();

        c1.setDetails("Gavi", "gavikavluar@gmail.com", 989898989898L);
        c1.displayDetails();
    }

}

package Level1Practice;

public class Movie {
    String movieName;
    String customerName;
    int numberOfTickets;
    double price;

    void calculateBill() {
        double totalBill = price * numberOfTickets;

        System.out.println("Movie Ticket Details");
        System.out.println("Movie Name: " + movieName);
        System.out.println("customerName: " + customerName);
        System.out.println("Number Of Tickets:" + numberOfTickets);
        System.out.println("Price per Person: " + price);
        System.out.println("Total Bill: " + totalBill);
    }

    public static void main(String[] args) {
        Movie m1 = new Movie();

        m1.movieName = "Devil";
        m1.customerName = "Gavi";
        m1.numberOfTickets = 2;
        m1.price = 250;

        m1.calculateBill();
    }

}

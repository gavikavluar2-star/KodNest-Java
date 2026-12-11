package Level1Practice;

public class Bank {
    String accountHolderName;
    long accountNumber;
    double balance;

    void displayDetails() {
        System.out.println("BANK ACCOUNT DETAILS");
        System.out.println("Account Holder Name : " + accountHolderName);
        System.out.println("Account NUmber : " + accountNumber);
        System.out.println("Balance: " + balance);
    }

    public static void main(String[] args) {
        Bank a1 = new Bank();

        a1.accountHolderName = "GAVI";
        a1.accountNumber = 4646837282L;
        a1.balance = 30000.00;

        a1.displayDetails();

    }
}

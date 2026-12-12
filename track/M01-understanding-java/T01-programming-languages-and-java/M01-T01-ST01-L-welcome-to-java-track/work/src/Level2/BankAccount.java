package Level2;

public class BankAccount {
    String accountHolderName;
    double balance;

    void deposit(double amount) {
        this.balance += amount;
        System.out.println("Deposited: " + amount);
    }

    void displayAmount() {
        System.out.println("Name: " + accountHolderName);
        System.out.println("Updated Amount: " + balance);
    }

    public static void main(String[] args) {
        BankAccount b1 = new BankAccount();

        b1.accountHolderName = "Gavi";
        b1.balance = 2500.00;

        b1.deposit(7000.00);
        b1.displayAmount();
    }
}

package Projectpractice;

public class Bank {
    long accountNumber;
    String name;
    double balance;

    Bank(long accountNumber, String name, double balance) {
        this.accountNumber = accountNumber;
        this.name = name;
        this.balance = balance;
    }

    // Method to deposit money
    void deposit(double amount) {
        if (amount > 0) {
            balance = balance + amount;
            System.out.println("Amount Deposited: " + amount);
        } else {
            System.out.println("Invalid deposit amount");
        }
    }

    // Method to withdraw money
    void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance = balance - amount;
            System.out.println("Amount Withdrawn: " + amount);
        } else {
            System.out.println("Insufficient balance or invalid amount");
        }
    }

    void display() {
        System.out.println("Bank Account Details");
        System.out.println("-----------------------------");
        System.out.println("Account Number : " + accountNumber);
        System.out.println("NameL: " + name);
        System.out.println("Current Balance: " + balance);
        System.out.println();
    }

    public static void main(String[] args) {
        Bank b1 = new Bank(3434343567L, "Gavi", 20000.00);

        b1.deposit(40000.00);

        b1.withdraw(2000.00);

        b1.display();
    }

}

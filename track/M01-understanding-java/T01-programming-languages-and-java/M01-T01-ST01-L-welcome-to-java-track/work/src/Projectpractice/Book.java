package Projectpractice;

public class Book {
    int bookId;
    String bookName;
    String author;
    double price;

    Book(int bookId, String bookName, String author, double price) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.author = author;
        this.price = price;
    }

    void displayDetails() {
        System.out.println("--------------------------");
        System.out.println("Library Management");
        System.out.println("--------------------------");
        System.out.println("Book Id: " + bookId);
        System.out.println("Book Name: " + bookName);
        System.out.println("Author: " + author);
        System.out.println("Price: " + price);
        System.out.println("--------------------------");
        System.out.println();
    }

    public static void main(String[] args) {
        Book b1 = new Book(101, "Java Programming", "John Doe", 500.0);
        Book b2 = new Book(102, "Python Programming", "Jane Doe", 600.0);
        Book b3 = new Book(103, "C++ Programming", "Bob Smith", 700.0);

        b1.displayDetails();
        b2.displayDetails();
        b3.displayDetails();
    }
}

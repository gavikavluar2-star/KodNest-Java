package Projectpractice;

public class Student {
    String name;
    int rollnumber;
    int marks1;
    int marks2;
    int marks3;

    Student(String name, int rollnumber, int marks1, int marks2, int marks3) {
        this.name = name;
        this.rollnumber = rollnumber;
        this.marks1 = marks1;
        this.marks2 = marks2;
        this.marks3 = marks3;
    }

    int calculatetotal() {
        return marks1 + marks2 + marks3;
    }

    double calculateAverage() {
        return calculatetotal() / 3.0;
    }

    void displayDetails() {
        System.out.println("--:Student Marks Sheet:--");
        System.out.println("Name:" + name);
        System.out.println("Roll Number: " + rollnumber);
        System.out.println("Marks in Physics: " + marks1);
        System.out.println("Marks in Kannada: " + marks2);
        System.out.println("Marks in English: " + marks3);
        System.out.println("Total Marks: " + calculatetotal());
        System.out.println("Average: " + calculateAverage());
        System.out.println("");
        System.out.println("----------------------------");
    }

    public static void main(String[] args) {
        Student s1 = new Student("Gavi", 22, 88, 87, 96);
        Student s2 = new Student("Madhu", 23, 97, 88, 98);

        s1.displayDetails();
        s2.displayDetails();

    }

}

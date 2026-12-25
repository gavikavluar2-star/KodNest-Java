package Projectpractice;

public class Patient {

    int patientId;
    String patientName;
    int age;
    double consultationFee;

    // Default Constructor
    Patient() {
        patientId = 0;
        patientName = "Unknown";
        age = 0;
        consultationFee = 0;
    }

    // Parameterized Constructor 1
    Patient(int patientId, String patientName) {
        this.patientId = patientId;
        this.patientName = patientName;
        age = 0;
        consultationFee = 500;
    }

    // Parameterized Constructor 2
    Patient(int patientId, String patientName, int age, double consultationFee) {
        this.patientId = patientId;
        this.patientName = patientName;
        this.age = age;
        this.consultationFee = consultationFee;
    }

    // Method to calculate hospital bill
    double calculateBill() {
        return consultationFee + 1000;
    }

    // Method to display patient details
    void displayDetails() {
        System.out.println("Patient ID: " + patientId);
        System.out.println("Patient Name: " + patientName);
        System.out.println("Age: " + age);
        System.out.println("Consultation Fee: " + consultationFee);
        System.out.println("Total Hospital Bill: " + calculateBill());
        System.out.println("-------------------------");
    }

    public static void main(String[] args) {

        // Creating three objects using constructor overloading
        Patient p1 = new Patient(101, "Madhu", 22, 700);

        Patient p2 = new Patient(102, "Gavi", 22, 500);

        Patient p3 = new Patient(103, "Rahul", 25, 800);

        // Displaying patient details
        p1.displayDetails();
        p2.displayDetails();
        p3.displayDetails();
    }
}

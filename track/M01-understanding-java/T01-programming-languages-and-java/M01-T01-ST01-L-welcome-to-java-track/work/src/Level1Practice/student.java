package Level1Practice;

public class student {
    String name;
    int rollNumber;
    int age;

    void displayDetails() {
        System.out.println("Student Details");
        System.out.println("Name : " + name);
        System.out.println("Roll No: " + rollNumber);
        System.out.println("Age: " + age);
    }

    public static void main(String[] args) {
        student a1 = new student();

        a1.name = "Gavi";
        a1.rollNumber = 201;
        a1.age = 22;

        a1.displayDetails();

    }
}

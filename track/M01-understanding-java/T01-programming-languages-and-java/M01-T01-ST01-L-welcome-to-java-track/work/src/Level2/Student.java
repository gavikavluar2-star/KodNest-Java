package Level2;

public class Student {
    String name;
    int age;
    String collegeName;

    void setStudentDetails(String name, int age, String collegeName) {
        this.name = name;
        this.age = age;
        this.collegeName = collegeName;
    }

    void displayStudentDetails() {
        System.out.println("Student Deatils");
        System.out.println("----------------------");
        System.out.println("Student Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("College Name: " + collegeName);
    }

    public static void main(String[] args) {
        Student s1 = new Student();

        s1.setStudentDetails("Gavi", 22, "Chetan college Of BBA and BCA");
        s1.displayStudentDetails();
    }
}

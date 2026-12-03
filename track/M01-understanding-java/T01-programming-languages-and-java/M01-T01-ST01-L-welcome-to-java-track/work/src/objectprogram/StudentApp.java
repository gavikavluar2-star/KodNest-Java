package objectprogram;

public class StudentApp {
    public static void main(String[] args){
        Student s1 = new Student();
        s1.roll = 12;
        s1.name = "Raja";
        System.out.println("Roll: " + s1.roll);
        System.out.println("Name: " + s1.name);
        s1.run();
    }
    
}

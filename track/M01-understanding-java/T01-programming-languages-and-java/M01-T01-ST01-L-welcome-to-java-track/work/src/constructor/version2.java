package constructor;

public class version2 {
    String name;
    int age;
    double height;

    version2(String name, int age, double height) {
        this.name = name;
        this.age = age;
        this.height = height;
    }

    void display() {
        System.out.println(name);
        System.out.println(age);
        System.out.println(height);
    }

    public static void main(String[] args) {
        version2 v1 = new version2("Raj", 22, 5.5);
        v1.display();
    }
}

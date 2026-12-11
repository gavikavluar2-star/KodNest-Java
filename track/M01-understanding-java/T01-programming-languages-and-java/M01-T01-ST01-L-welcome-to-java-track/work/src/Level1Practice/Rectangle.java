package Level1Practice;

public class Rectangle {
    int length;
    int breadth;

    void CalculateArea() {
        int area = length * breadth;

        System.out.println("Area of Rectangle");
        System.out.println("Length: " + length);
        System.out.println("Breadth: " + breadth);
        System.out.println("Area of Rectangle: " + area);
    }

    public static void main(String[] args) {
        Rectangle r1 = new Rectangle();

        r1.length = 30;
        r1.breadth = 45;

        r1.CalculateArea();
    }

}

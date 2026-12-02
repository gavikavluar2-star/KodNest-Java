package scan;
import java.util.Scanner;
public class pgm3 {
    public static void main(String[] args){
        Scanner Scan = new Scanner(System.in);

        System.out.println("Enter You Age: ");
        int age = Scan.nextInt();
        System.out.println("Your Age is : " + age);

        System.out.println("Your Height: ");
        double height = Scan.nextDouble();
        System.out.println("Your Height is : " + height);

        Scan.nextLine();

        System.out.println("Enter You Name: ");
        String name = Scan.nextLine();
        System.out.println("Your Full Name is : " + name);

        Scan.close();
    }

}


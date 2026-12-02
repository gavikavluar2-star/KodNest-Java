package scan;
import java.util.Scanner;
public class pgm1 {
    public static void main(String[] args){

        Scanner scan = new Scanner(System.in);

        System.out.println("Enter a byte value: ");
        byte a = scan.nextByte();
        System.out.println("Byte Value is: " + a);

        System.out.println("Enter a short value: ");
        short b = scan.nextShort();
        System.out.println("Short Value is: " + b);

        System.out.println("Enter a int value: ");
        int c = scan.nextInt();
        System.out.println("Int Value is: " + c);

        System.out.println("Enter a long value: ");
        long d = scan.nextLong();
        System.out.println("Long Value is: " + d);

        System.out.println("Enter a float value: ");
        float e = scan.nextFloat();
        System.out.println("Float Value is: " + e);

        System.out.println("Enter a double value: ");
        double f = scan.nextDouble();
        System.out.println("Double Value is: " + f);

        System.out.println("Enter a boolean value: ");
        boolean g = scan.nextBoolean();
        System.out.println("Boolean Value is: " + g);

        scan.close();

    }
    
}

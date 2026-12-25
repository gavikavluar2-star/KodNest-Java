package Projectpractice;

public class Calculator {
    // Addition of Two Numbers
    int add(int a, int b) {
        return a + b;
    }

    // Addition of Three Numbers
    int add(int a, int b, int c) {
        return a + b + c;
    }

    // Addition of two Decimal Numbers
    double add(double a, double b) {
        return a + b;
    }

    // Substraction of Two Numbers
    int sub(int a, int b) {
        return a - b;
    }

    // multiplication
    int mul(int a, int b) {
        return a * b;
    }

    // division
    double div(double a, double b) {
        if (b != 0) {
            return a / b;
        } else {
            System.out.println("Cannot Divide By Zero");
            return 0;
        }
    }

    public static void main(String[] args) {

        Calculator c1 = new Calculator();

        System.out.println("Addition Of Two Numbers: " + c1.add(5, 10));
        System.out.println("Addition Of Three Numbers: " + c1.add(5, 10, 15));
        System.out.println("Addition Of Two Decimal Numbers: " + c1.add(5.5, 10.5));
        System.out.println("Substraction Of Two Numbers: " + c1.sub(5, 10));
        System.out.println("Multiplication Of Two Numbers: " + c1.mul(5, 10));
        System.out.println("Division Of Two Numbers: " + c1.div(60, 10));

    }

}

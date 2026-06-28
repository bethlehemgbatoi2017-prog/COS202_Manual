// NUMBER AND MATHEMATICS
import java.util.Scanner;

public class Lab2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 1. Calculator
        System.out.print("Enter first number: ");
        double num1 = sc.nextDouble();
        System.out.print("Enter second number: ");
        double num2 = sc.nextDouble();

        System.out.println("Sum: " + (num1 + num2));
        System.out.println("Sub: " + (num1 - num2));
        System.out.println("Mul: " + (num1 * num2));
        System.out.println("Div: " + (num1 / num2)); // Use double to avoid 5/2=2 issue

        // 2. Random 1-100: Math.random() gives 0.0 to 0.999
        int random = (int)(Math.random() * 100) + 1; // *100 then +1
        System.out.println("Random 1-100: " + random);

        // 3. Area of circle
        System.out.print("Enter radius: ");
        double r = sc.nextDouble();
        double area = Math.PI * r * r; // Math.PI = 3.14159...
        System.out.println("Area: " + area);

        // 4. Overflow demo
        int maxInt = Integer.MAX_VALUE; // 2147483647
        System.out.println("Max int: " + maxInt);
        System.out.println("Max int + 1: " + (maxInt + 1)); // Overflows to negative
        long fixed = (long)maxInt + 1; // Use long to fix
        System.out.println("Using long: " + fixed);

        sc.close();
    }
}
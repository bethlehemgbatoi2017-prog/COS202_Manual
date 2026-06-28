//METHODS
import java.util.Scanner;

public class Lab5 {
    // 1. Factorial method
    public static long factorial(int n) {
        long fact = 1;
        for(int i = 1; i <= n; i++) {
            fact *= i;
        }
        return fact;
    }

    // 2. Method Overloading - same name, different parameters
    public static double calculateArea(double radius) { // circle
        return Math.PI * radius * radius;
    }
    public static double calculateArea(double length, double width) { // rectangle
        return length * width;
    }

    // 3. Prime Check
    public static boolean isPrime(int n) {
        if(n <= 1) return false;
        for(int i = 2; i <= Math.sqrt(n); i++) { // check till sqrt for efficiency
            if(n % i == 0) return false;
        }
        return true;
    }

    // 4. String Repeater
    public static String repeatString(String s, int n) {
        String result = "";
        for(int i = 0; i < n; i++) {
            result += s;
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Factorial of: ");
        int n = sc.nextInt();
        System.out.println("Factorial: " + factorial(n));

        System.out.println("Circle area r=5: " + calculateArea(5.0));
        System.out.println("Rectangle area 4x6: " + calculateArea(4.0, 6.0));

        System.out.print("Check prime: ");
        int p = sc.nextInt();
        System.out.println(p + " is prime? " + isPrime(p));

        sc.nextLine();
        System.out.print("String to repeat: ");
        String s = sc.nextLine();
        System.out.print("Repeat times: ");
        int times = sc.nextInt();
        System.out.println("Result: " + repeatString(s, times));

        sc.close();
    }
}
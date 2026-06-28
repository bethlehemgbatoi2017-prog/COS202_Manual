//RECURSION(SIMPLE)
import java.util.Scanner;

public class Lab7 {
    // 1. Fibonacci: fib(n) = fib(n-1) + fib(n-2)
    public static int fibonacci(int n) {
        if(n <= 1) return n; // base case
        return fibonacci(n-1) + fibonacci(n-2);
    }

    // 2. Sum of digits recursive
    public static int sumDigits(int n) {
        if(n == 0) return 0; // base case
        return (n % 10) + sumDigits(n / 10); // last digit + rest
    }

    // 3. Power recursive
    public static long power(int base, int exp) {
        if(exp == 0) return 1; // base case
        return base * power(base, exp - 1);
    }

    // 4. Reverse string recursive
    public static String reverseRec(String s) {
        if(s.isEmpty()) return s; // base case
        return reverseRec(s.substring(1)) + s.charAt(0);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Fibonacci n: ");
        int n = sc.nextInt();
        System.out.println("Fib(" + n + ") = " + fibonacci(n));

        System.out.print("Sum digits of: ");
        int num = sc.nextInt();
        System.out.println("Sum: " + sumDigits(num));

        System.out.print("Base and exponent: ");
        int b = sc.nextInt();
        int e = sc.nextInt();
        System.out.println(b + "^" + e + " = " + power(b, e));

        sc.nextLine();
        System.out.print("String to reverse: ");
        String s = sc.nextLine();
        System.out.println("Reversed: " + reverseRec(s));

        sc.close();
    }
}
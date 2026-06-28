//INTRODUCTION TO JAVA
import java.util.Scanner;

public class Lab1 {
    public static void main(String[] args) {
        // 1. Hello World modified - print your name
        System.out.println("Hello, Victor!");

        /* 2. Variables exercise
           int = whole numbers, double = decimals, boolean = true/false */
        int age = 17;
        double height = 1.75;
        boolean isStudent = true;

        System.out.println("Age: " + age);
        System.out.println("Height: " + height);
        System.out.println("Is student: " + isStudent);

        // 3. Comments: This is single-line //
        /*
           This is multi-line comment
           Used to explain code to humans. Java ignores it
        */

        // 4. Input with Scanner
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your name: ");
        String name = sc.nextLine(); // reads full line
        System.out.println("Hello, " + name + "! Welcome to Java");

        sc.close(); // Good practice to close scanner
    }
}

//LOOPS
import java.util.Scanner;

public class Lab6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 1. Sum 1 to n
        System.out.print("Enter n: ");
        int n = sc.nextInt();
        int sum = 0;
        for(int i = 1; i <= n; i++) {
            sum += i;
        }
        System.out.println("Sum 1 to " + n + " = " + sum);

        // 2. Number Guesser
        int secret = (int)(Math.random() * 100) + 1;
        int guess;
        System.out.println("Guess number 1-100:");
        while(true) {
            guess = sc.nextInt();
            if(guess < secret) System.out.println("Too low, try again");
            else if(guess > secret) System.out.println("Too high, try again");
            else {
                System.out.println("Correct! It was " + secret);
                break;
            }
        }

        // 3. Multiplication Table
        System.out.print("Table of: ");
        int table = sc.nextInt();
        for(int i = 1; i <= 12; i++) {
            System.out.println(table + " x " + i + " = " + (table * i));
        }

        // 4. 5x5 grid
        System.out.println("5x5 Grid:");
        for(int i = 0; i < 5; i++) { // rows
            for(int j = 0; j < 5; j++) { // columns
                System.out.print("* ");
            }
            System.out.println(); // new line after each row
        }

        sc.close();
    }
}
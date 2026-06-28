//LAB 18: ASSERTIONS
import java.util.Scanner;

class BankAccount2 {
    private double balance;

    BankAccount2(double balance) {
        assert balance >= 0 : "Balance cannot be negative"; // invariant
        this.balance = balance;
    }

    void withdraw(double amount) {
        assert amount > 0 : "Amount must be positive";
        assert amount <= balance : "Insufficient funds";
        balance -= amount;
    }
}

public class AssertionDemo {
    // 2. Array Bounds check
    static int getElement(int[] arr, int index) {
        assert index >= 0 && index < arr.length : "Index out of bounds: " + index;
        return arr[index];
    }

    // 4. Intentional bug for debugging
    static int factorial(int n) {
        assert n >= 0 : "n must be >= 0"; // catches bug early
        int fact = 1;
        for(int i = 1; i <= n; i++) fact *= i;
        return fact;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 1. Positive Number
        System.out.print("Enter positive number: ");
        int num = sc.nextInt();
        assert num > 0 : "Number must be positive";
        System.out.println("You entered: " + num);

        int[] arr = {10, 20, 30};
        System.out.println(getElement(arr, 1));

        BankAccount2 acc = new BankAccount2(1000);
        acc.withdraw(200);

        System.out.println("5! = " + factorial(5));

        sc.close();
    }
}
//ARRAYS
import java.util.Scanner;

public class Lab8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 1. Array Sum
        int[] arr = {2, 5, 8, 1, 9};
        int sum = 0;
        for(int num : arr) sum += num;
        System.out.println("Array sum: " + sum);

        // 2. Max Element
        int max = arr[0];
        for(int num : arr) {
            if(num > max) max = num;
        }
        System.out.println("Max element: " + max);

        // 3. Matrix Addition 2x2
        int[][] m1 = {{1, 2}, {3, 4}};
        int[][] m2 = {{5, 6}, {7, 8}};
        int[][] result = new int[2][2];

        for(int i = 0; i < 2; i++) {
            for(int j = 0; j < 2; j++) {
                result[i][j] = m1[i][j] + m2[i][j];
            }
        }
        System.out.println("Matrix Sum:");
        for(int i = 0; i < 2; i++) {
            for(int j = 0; j < 2; j++) {
                System.out.print(result[i][j] + " ");
            }
            System.out.println();
        }

        // 4. Array Reversal in place
        int[] arr2 = {1, 2, 3, 4, 5};
        int left = 0, right = arr2.length - 1;
        while(left < right) {
            // swap
            int temp = arr2[left];
            arr2[left] = arr2[right];
            arr2[right] = temp;
            left++;
            right--;
        }
        System.out.print("Reversed array: ");
        for(int num : arr2) System.out.print(num + " ");

        sc.close();
    }
}
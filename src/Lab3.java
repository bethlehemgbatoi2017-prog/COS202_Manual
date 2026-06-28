//CHARACTERS AND STRINGS
import java.util.Scanner;

public class Lab3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        // 1. Reverse String
        String reversed = "";
        for(int i = str.length() - 1; i >= 0; i--) {
            reversed += str.charAt(i);
        }
        System.out.println("Reversed: " + reversed);

        // 2. Vowel Counter - a,e,i,o,u
        int count = 0;
        str = str.toLowerCase(); // so A and a both count
        for(int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                count++;
            }
        }
        System.out.println("Vowels: " + count);

        // 3. Palindrome - same forward/backward
        if(str.equals(reversed)) {
            System.out.println(str + " is a palindrome");
        } else {
            System.out.println(str + " is not a palindrome");
        }

        // 4. Character Analysis + ASCII
        System.out.println("Char | ASCII");
        for(int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            int ascii = (int)ch; // typecast to int for ASCII value
            System.out.println(ch + " | " + ascii);
        }

        sc.close();
    }
}
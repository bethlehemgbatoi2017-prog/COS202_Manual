//SELECTIONS
import java.util.Scanner;

public class Lab4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 1. Grade Calculator
        System.out.print("Enter score 0-100: ");
        int score = sc.nextInt();
        if(score >= 90) System.out.println("Grade: A");
        else if(score >= 80) System.out.println("Grade: B");
        else if(score >= 70) System.out.println("Grade: C");
        else if(score >= 60) System.out.println("Grade: D");
        else System.out.println("Grade: F");

        // 2. Leap Year: divisible by 4, not 100 unless 400
        System.out.print("Enter year: ");
        int year = sc.nextInt();
        if((year % 4 == 0 && year % 100!= 0) || (year % 400 == 0)) {
            System.out.println(year + " is a leap year");
        } else {
            System.out.println(year + " is not a leap year");
        }

        // 3. Day of Week with switch
        sc.nextLine(); // clear buffer
        System.out.print("Enter day: ");
        String day = sc.nextLine();
        switch(day.toLowerCase()) {
            case "monday": System.out.println("Start of week"); break;
            case "friday": System.out.println("Jummah/JTGIF"); break;
            case "sunday": System.out.println("Rest day"); break;
            default: System.out.println("Midweek day");
        }

        // 4. Number Classifier
        System.out.print("Enter number: ");
        int num = sc.nextInt();
        if(num > 0) System.out.println("Positive");
        else if(num < 0) System.out.println("Negative");
        else System.out.println("Zero");

        sc.close();
    }
}
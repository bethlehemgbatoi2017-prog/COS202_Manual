//LAB 14 & 15: EXCEPTIONS AND FILE I/O
import java.io.*;
import java.util.Scanner;

// Custom Exception
class InvalidAgeException extends Exception {
    InvalidAgeException(String msg) { super(msg); }
}

public class ExceptionFileDemo {
    // 1. Division Handler
    static void divide(int a, int b) {
        try {
            System.out.println(a / b);
        } catch(ArithmeticException e) {
            System.out.println("Error: Cannot divide by zero");
        }
    }

    // 2. Custom Exception usage
    static void setAge(int age) throws InvalidAgeException {
        if(age < 0 || age > 120) throw new InvalidAgeException("Invalid age: " + age);
        System.out.println("Age set to " + age);
    }

    // 3. File Reader with IOException + Multiple catches
    static void readFile(String filename) {
        try {
            Scanner sc = new Scanner(new File(filename));
            while(sc.hasNextLine()) System.out.println(sc.nextLine());
            sc.close();
        } catch(FileNotFoundException e) {
            System.out.println("File not found: " + filename);
        } catch(IOException e) {
            System.out.println("IO Error: " + e.getMessage());
        }
    }

    // 4. Word Counter
    static int countWords(String filename) throws IOException {
        int count = 0;
        BufferedReader br = new BufferedReader(new FileReader(filename));
        String line;
        while((line = br.readLine())!= null) {
            String[] words = line.split("\\s+");
            count += words.length;
        }
        br.close();
        return count;
    }

    // 5. File Copier + Append Mode
    static void copyFile(String src, String dest) throws IOException {
        BufferedReader br = new BufferedReader(new FileReader(src));
        BufferedWriter bw = new BufferedWriter(new FileWriter(dest, true)); // true = append mode
        String line;
        while((line = br.readLine())!= null) {
            bw.write(line);
            bw.newLine();
        }
        br.close(); bw.close();
    }

    public static void main(String[] args) throws IOException {
        divide(10, 0);

        try { setAge(150); }
        catch(InvalidAgeException e) { System.out.println(e.getMessage()); }

        readFile("nonexistent.txt");

        // For word counter/copy, create "test.txt" first
        // System.out.println("Words: " + countWords("test.txt"));
        // copyFile("test.txt", "copy.txt");
    }
}
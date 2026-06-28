//LAB 19: BINARY FILE I/O
import java.io.*;
import java.util.ArrayList;

// 3. Custom Object - must implement Serializable
class Person implements Serializable {
    private static final long serialVersionUID = 1L; // version control
    String name;
    int age;
    transient String password; // transient = won't be serialized

    Person(String name, int age, String pwd) {
        this.name = name; this.age = age; this.password = pwd;
    }

    public String toString() {
        return name + ", " + age + ", pwd=" + password; // password will be null after deserialization
    }
}

public class Lab19 {
    public static void main(String[] args) {
        String file = "data.ser";

        // 1. Serialize ArrayList
        ArrayList<Person> people = new ArrayList<>();
        people.add(new Person("Alice", 20, "1234"));
        people.add(new Person("Ahmed", 19, "abcd"));

        try(ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(file))) {
            oos.writeObject(people);
            System.out.println("Serialized");
        } catch(IOException e) { e.printStackTrace(); }

        // Read back
        try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            ArrayList<Person> readPeople = (ArrayList<Person>) ois.readObject();
            System.out.println("Deserialized: " + readPeople);
        } catch(IOException | ClassNotFoundException | InvalidClassException e) {
            // 4. Handle InvalidClassException
            System.out.println("Error: " + e.getMessage());
        }

        // 2. Binary Counter - write ints to binary file
        try(DataOutputStream dos = new DataOutputStream(new FileOutputStream("numbers.bin"))) {
            for(int i = 1; i <= 5; i++) dos.writeInt(i);
        } catch(IOException e) { e.printStackTrace(); }

        try(DataInputStream dis = new DataInputStream(new FileInputStream("numbers.bin"))) {
            while(dis.available() > 0) System.out.print(dis.readInt() + " ");
        } catch(IOException e) { e.printStackTrace(); }
    }
}
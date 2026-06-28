//LAB 17: INTERFACES
import java.util.*;

// 1. Printable Interface
interface Printable {
    void print(); // all methods public abstract by default
}

class Book implements Printable {
    String title;
    Book(String t) { title = t; }
    @Override
    public void print() { System.out.println("Printing book: " + title); }
}

class Document implements Printable {
    String name;
    Document(String n) { name = n; }
    @Override
    public void print() { System.out.println("Printing document: " + name); }
}

// 2. Multiple Interfaces + 3. Default Method
interface Drawable {
    void draw();
    default void display() { // default method = has body
        System.out.println("Displaying shape");
    }
}

interface Movable {
    void move();
}

class Circle implements Drawable, Movable { // implements multiple
    @Override
    public void draw() { System.out.println("Drawing circle"); }
    @Override
    public void move() { System.out.println("Moving circle"); }
}

// 4. Comparable Interface - sort objects
class Student implements Comparable<Student> {
    String name;
    int marks;
    Student(String n, int m) { name = n; marks = m; }

    @Override
    public int compareTo(Student other) {
        return this.marks - other.marks; // sort by marks ascending
    }

    public String toString() { return name + ": " + marks; }
}

public class InterfaceDemo {
    public static void main(String[] args) {
        Printable p = new Book("Java Basics");
        p.print();

        Drawable d = new Circle();
        d.draw(); d.display(); // default method

        List<Student> list = Arrays.asList(
            new Student("Ahmed", 85),
            new Student("Zainab", 92),
            new Student("Ali", 78)
        );
        Collections.sort(list); // uses compareTo
        System.out.println("Sorted by marks: " + list);
    }
}
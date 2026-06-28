//OBJECTS AND CLASSES
// 1. Rectangle Class
class Rectangle {
    double width, height; // fields

    Rectangle(double w, double h) {
        this.width = w; // 'this' distinguishes instance var from parameter
        this.height = h;
    }

    double area() {
        return width * height;
    }

    double perimeter() {
        return 2 * (width + height);
    }
}

// 2. Counter Class - count instances created
class Counter {
    static int count = 0; // static = shared by all objects

    Counter() {
        count++; // runs every time new Counter() is called
    }

    static int getCount() {
        return count;
    }
}

// 3. Book Class
class Book {
    String title, author;

    Book(String title, String author) {
        this.title = title;
        this.author = author;
    }

    void displayDetails() {
        System.out.println("Title: " + title + ", Author: " + author);
    }
}

// 4. Student Manager
class Student {
    String name;
    int age;

    void introduce() {
        System.out.println("I am " + name + ", " + age + " years old.");
    }
}

public class Lab9 {
    public static void main(String[] args) {
        // Rectangle test
        Rectangle r = new Rectangle(5, 3);
        System.out.println("Area: " + r.area() + ", Perimeter: " + r.perimeter());

        // Counter test
        new Counter(); new Counter(); new Counter();
        System.out.println("Objects created: " + Counter.getCount());

        // Book test
        Book b = new Book("48 Laws", "Robert Greene");
        b.displayDetails();

        // Student Manager test
        Student s1 = new Student(); s1.name = "Alice"; s1.age = 20;
        Student s2 = new Student(); s2.name = "Ahmed"; s2.age = 19;
        s1.introduce();
        s2.introduce();
    }
}
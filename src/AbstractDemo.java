//LAB 16:INTERFACES 
// 1. Abstract Animal
abstract class Animal {
    String name;
    Animal(String name) { this.name = name; }

    // abstract method = no body, must be overridden
    abstract void makeSound();

    // concrete method = shared code
    void sleep() { System.out.println(name + " is sleeping"); }
}

class Dog extends Animal {
    Dog(String name) { super(name); }
    @Override
    void makeSound() { System.out.println(name + " says Woof!"); }
}

class Cat extends Animal {
    Cat(String name) { super(name); }
    @Override
    void makeSound() { System.out.println(name + " says Meow!"); }
}

// 2. Vehicle System
abstract class Vehicle {
    String brand;
    Vehicle(String brand) { this.brand = brand; }
    abstract void start(); // must implement

    void stop() { System.out.println(brand + " stopped"); } // shared code
}

class Car extends Vehicle {
    Car(String brand) { super(brand); }
    @Override
    void start() { System.out.println(brand + " car engine started"); }
}

class Truck extends Vehicle {
    Truck(String brand) { super(brand); }
    @Override
    void start() { System.out.println(brand + " truck engine started"); }
}

// 3. Shape Hierarchy - extend with Rectangle + Triangle
abstract class Shape {
    abstract double getArea();
    void display() { System.out.println("Area: " + getArea()); }
}

class RectangleShape extends Shape {
    double width, height;
    RectangleShape(double w, double h) { width = w; height = h; }
    @Override
    double getArea() { return width * height; }
}

class Triangle extends Shape {
    double base, height;
    Triangle(double b, double h) { base = b; height = h; }
    @Override
    double getArea() { return 0.5 * base * height; }
}

// 4. Abstract Bank
abstract class BankAccount {
    protected double balance; // protected = accessible in subclasses

    BankAccount(double balance) { this.balance = balance; }

    abstract void withdraw(double amount); // different rules per account type

    void deposit(double amount) { balance += amount; } // shared logic

    double getBalance() { return balance; }
}

class SavingsAccount extends BankAccount {
    SavingsAccount(double balance) { super(balance); }
    @Override
    void withdraw(double amount) {
        if(balance - amount >= 500) { // min balance rule
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
        } else System.out.println("Min balance 500 required");
    }
}

class CurrentAccount extends BankAccount {
    CurrentAccount(double balance) { super(balance); }
    @Override
    void withdraw(double amount) {
        balance -= amount; // no min balance
        System.out.println("Withdrawn: " + amount);
    }
}

public class AbstractDemo {
    public static void main(String[] args) {
        Animal a = new Dog("Buddy");
        a.makeSound(); a.sleep();

        Vehicle v = new Truck("Volvo");
        v.start(); v.stop();

        Shape s1 = new RectangleShape(4, 5);
        Shape s2 = new Triangle(6, 8);
        s1.display(); s2.display();

        BankAccount acc = new SavingsAccount(2000);
        acc.withdraw(1800); // fails due to min balance
    }
}
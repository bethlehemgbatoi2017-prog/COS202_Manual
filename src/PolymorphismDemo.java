//LAB 13: POLYMORPHISM
class Animal {
    void makeSound() {
        System.out.println("Animal sound");
    }
}

class Dog extends Animal {
    @Override
    void makeSound() {
        System.out.println("Woof!");
    }
}

class Cat extends Animal {
    @Override
    void makeSound() {
        System.out.println("Meow!");
    }
}

public class PolymorphismDemo {
    // Polymorphic method - accepts any Shape
    static void printArea(Shape s) {
        System.out.println("Area = " + s.getArea()); 
    }

    public static void main(String[] args) {
        // Polymorphic Array
        Shape[] shapes = {new Circle(3), new RectangleShape(2, 5)};
        for(Shape s : shapes) printArea(s);

        // Animal Sounds + Dynamic Binding
        Animal a1 = new Dog(); // superclass ref, subclass object
        Animal a2 = new Cat();
        a1.makeSound(); // prints Woof! - decided at runtime
        a2.makeSound(); // prints Meow!

        // instanceof check
        if(a1 instanceof Dog) System.out.println("a1 is a Dog");
    }
}
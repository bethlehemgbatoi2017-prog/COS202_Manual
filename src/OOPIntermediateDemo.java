//LAB 10: OBJECT-ORIENTED THINKING
// 1. Car Class with encapsulation - private fields + getters/setters
class Car {
    private int speed; 
    private String model;

    Car(String model) {
        this.model = model;
        this.speed = 0;
    }

    public void accelerate() { speed += 10; }
    public void brake() { speed = Math.max(0, speed - 10); }
    public int getSpeed() { return speed; }
    public String getModel() { return model; }
}

// 2. Shape Hierarchy + 3. Shape Area with method overriding
abstract class Shape {
    abstract double getArea(); 
}

class Circle extends Shape {
    double radius;
    Circle(double r) { this.radius = r; }

    @Override 
    double getArea() {
        return Math.PI * radius * radius;
    }
}

class RectangleShape extends Shape {
    double width, height;
    RectangleShape(double w, double h) { width = w; height = h; }

    @Override
    double getArea() {
        return width * height;
    }
}

// 4. Inventory System
class Item {
    String name;
    int quantity;
    Item(String name, int q) { this.name = name; this.quantity = q; }
}

class Inventory {
    Item[] items = new Item[10];
    int count = 0;

    void addItem(Item item) {
        if(count < items.length) items[count++] = item;
    }

    void printInventory() {
        for(int i = 0; i < count; i++) {
            System.out.println(items[i].name + ": " + items[i].quantity);
        }
    }
}

public class OOPIntermediateDemo {
    public static void main(String[] args) {
        Car car = new Car("Toyota");
        car.accelerate(); car.accelerate();
        System.out.println(car.getModel() + " speed: " + car.getSpeed());

        Shape[] shapes = {new Circle(5), new RectangleShape(4, 6)};
        for(Shape s : shapes) System.out.println("Area: " + s.getArea());

        Inventory inv = new Inventory();
        inv.addItem(new Item("Laptop", 5));
        inv.addItem(new Item("Mouse", 20));
        inv.printInventory();
    }
}
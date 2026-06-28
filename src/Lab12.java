// INHERITANCE
class Vehicle {
    String brand;
    Vehicle(String brand) { // superclass constructor
        this.brand = brand;
        System.out.println("Vehicle constructor called");
    }
}

class CarVehicle extends Vehicle {
    int doors;
    CarVehicle(String brand, int doors) {
        super(brand); // calls Vehicle constructor first
        this.doors = doors;
        System.out.println("Car constructor called");
    }
}

class Bicycle extends Vehicle {
    Bicycle(String brand) {
        super(brand);
    }
}

class Employee {
    String name;
    Employee(String name) { this.name = name; }
}

class Manager extends Employee {
    int teamSize;
    Manager(String name, int teamSize) {
        super(name);
        this.teamSize = teamSize;
    }
}

class Developer extends Employee {
    String language;
    Developer(String name, String lang) {
        super(name);
        this.language = lang;
    }
}
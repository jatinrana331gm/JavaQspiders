package com.tcs.assignemntss.oops;

class Animal {
    void eat() {
        System.out.println("Animal is eating");
        
    }
}

class Dog extends Animal {
    void bark() {
        System.out.println("Dog is barking");
    }
}

class Vehicle {
    void start() {
        System.out.println("Vehicle is starting");
    }
}

class Car extends Vehicle {
    void drive() {
        System.out.println("Car is driving");
    }
}

class Shape {
    void draw() {
        System.out.println("Drawing a shape");
    }
}

class Circle extends Shape {
    void area() {
        System.out.println("Area = πr²");
    }
}

class Employee {
    void work() {
        System.out.println("Employee is working");
    }
}

class Manager extends Employee {
    void manage() {
        System.out.println("Manager is managing the team");
    }
}

class Computer {
    void boot() {
        System.out.println("Computer is booting");
    }
}

class Laptop extends Computer {
    void portable() {
        System.out.println("Laptop is portable");
    }
}

public class AllInheritanceExample {
    public static void main(String[] args) {

        Dog d = new Dog();
        d.eat();
        d.bark();

        Car c = new Car();
        c.start();
        c.drive();

        Circle ci = new Circle();
        ci.draw();
        ci.area();

        Manager m = new Manager();
        m.work();
        m.manage();

        Laptop l = new Laptop();
        l.boot();
        l.portable();
    }
}

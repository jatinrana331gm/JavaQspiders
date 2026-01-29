package com.ems.login;


class Vehicle {
    public void start() {
        System.out.println("Vehicle starts");
    }
}

class Car extends Vehicle {
    public void drive() {
        System.out.println("Car drives");
    }
}

public class SportsCar extends Car {
    public void race() {
        System.out.println("SportsCar races");
    }

    public static void main(String[] args) {
        SportsCar sc = new SportsCar();
        sc.start();
        sc.drive();
        sc.race();
    }
}

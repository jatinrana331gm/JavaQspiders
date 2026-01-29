package com.tcs.assignmentss.constructors;

public class Laptop {

    String brand;
    String model;
    double price;
    int ram;
    int storage; 

    Laptop(String brand, String model, double price, int ram, int storage) {
        this.brand = brand;
        this.model = model;
        this.price = price;
        this.ram = ram;
        this.storage = storage;
    }

    public static void main(String[] args) {

        Laptop l1 = new Laptop("HP", "Pavilion 15", 59999.00, 16, 512);
        Laptop l2 = new Laptop("Dell", "Inspiron 14", 54999.00, 8, 256);
        Laptop l3 = new Laptop("Lenovo", "IdeaPad Slim 5", 62999.00, 16, 512);
        Laptop l4 = new Laptop("Asus", "VivoBook 16", 57999.00, 8, 512);
        Laptop l5 = new Laptop("Apple", "MacBook Air M2", 99999.00, 8, 256);

        System.out.println(l1.brand);
        System.out.println(l1.model);
        System.out.println(l1.price);
        System.out.println(l1.ram);
        System.out.println(l1.storage);
        System.out.println("----------------------");

        System.out.println(l2.brand);
        System.out.println(l2.model);
        System.out.println(l2.price);
        System.out.println(l2.ram);
        System.out.println(l2.storage);
        System.out.println("----------------------");

        System.out.println(l3.brand);
        System.out.println(l3.model);
        System.out.println(l3.price);
        System.out.println(l3.ram);
        System.out.println(l3.storage);
        System.out.println("----------------------");

        System.out.println(l4.brand);
        System.out.println(l4.model);
        System.out.println(l4.price);
        System.out.println(l4.ram);
        System.out.println(l4.storage);
        System.out.println("----------------------");

        System.out.println(l5.brand);
        System.out.println(l5.model);
        System.out.println(l5.price);
        System.out.println(l5.ram);
        System.out.println(l5.storage);
        System.out.println("----------------------");
    }
}

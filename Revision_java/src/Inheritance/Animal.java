package Inheritance;

class Animals {
    void eat() {
        System.out.println("Animal eats food");
    }
}

class Dog extends Animals {
    void bark() {
        System.out.println("Dog barks");
    }
}

public class Animal {
    public static void main(String[] args) {
        Dog d = new Dog();
        d.eat();
        d.bark();
    }
}

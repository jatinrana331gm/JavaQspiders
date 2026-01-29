package OOPS;

public class PolyRun {
    void sound() {
        System.out.println("Animal makes sound");
    }

    public static void main(String[] args) {
        PolyRun a = new Horse();   // Polymorphism
        a.sound();                // Horse neighs
    }
}

class Horse extends PolyRun {
    void sound() {
        System.out.println("Horse neighs");
    }
}

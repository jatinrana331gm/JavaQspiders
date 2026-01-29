package Revsion;

public class Inh1 {
    String color;
}

class Triangle extends Inh1 {

    public void m1() {
        System.out.println("hello");
        System.out.println("Color is: " + color);
    }

    public static void main(String[] args) {
        Inh1 t = new Triangle();   // upcasting
        t.color = "blue";

        Triangle t1 = (Triangle) t; // downcasting
        t1.m1();
    }
}

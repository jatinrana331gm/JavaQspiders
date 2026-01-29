package Inheritance;

public class Cow extends Animals {

    void food() {
        System.out.println("Cow food needed");
    }

    public static void main(String[] args) {
        Cow c = new Cow();
        c.food();
    }
}

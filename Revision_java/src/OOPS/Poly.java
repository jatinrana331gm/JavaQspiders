package OOPS;

public class Poly {

    void add(int a, int b) {
        System.out.println(a + b);
    }

    void add(int a, int b, int c) {
        System.out.println(a + b + c);
    }

    public static void main(String[] args) {
        Poly p = new Poly();
        p.add(10, 20);
        p.add(10, 20, 30);
    }
}

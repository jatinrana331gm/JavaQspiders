package com.tcs.amazon.home;

public class Home {

    public static void m1() {
        System.out.println("hy");
    }

    protected static void m2() {
        System.out.println("hy");
    }

    private static void m3() {
        System.out.println("hy");
    }

    public void m4() {
        System.out.println("hy");
    }

    public static int m5(int a, int b) {
        int c = a + b;
        System.out.println(c);
        return c;
    }

    public static  void  tm6() {
        System.out.println("hy");
        
    }
    public static void main(String[] args) {

        System.out.println("hy");
        System.out.println("hello");

        // Calling static methods
        m1();
        m2();
        m3();

        // Call m5 with values
        m5(20, 49);
    }

}

package com.ems.login;


class X {
    public void m1() {
        System.out.println("Class X");
    }
}

class Y extends X {
    public void m2() {
        System.out.println("Class Y");
    }
}

public class Z extends Y {
    public void m3() {
        System.out.println("Class Z");
    }

    public static void main(String[] args) {
        Z obj = new Z();
        obj.m1();
        obj.m2();
        obj.m3();
    }
}

package com.ems.login;


class Parent {
    public void p() {
        System.out.println("Parent Class");
    }
}

public class Child1 extends Parent {

    public static void main(String[] args) {
        Child1 c1 = new Child1();
        c1.p();

        Child2 c2 = new Child2();
        c2.p();
    }
}

class Child2 extends Parent {
	
	
}


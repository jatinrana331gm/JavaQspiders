package com.ems.login;

//class A is NOT public
class A {
 public void show() {
     System.out.println("Parent A");
 }
}

//class B is public → file name must be B.java
public class B extends A {
 public void display() {
     System.out.println("Child B");
 }

 public static void main(String[] args) {
     B obj = new B();
     obj.show();
     obj.display();
 }
}


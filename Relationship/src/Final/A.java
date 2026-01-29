package Final;

public class A {
    public void m1() {
        System.out.println("A");
    }
}

class B extends A {
  int a = 10;
    int c = 20;

  final public void m1() {
        System.out.println("B");
    }

}

class Test {
    public static void main(String[] args) {
        final B b = new B();

        System.out.println(b.a); 
        System.out.println(b.c); 

        b.a = 30;  
        b.c = 40;  

        System.out.println(b.a);
        System.out.println(b.c);       
    }
}

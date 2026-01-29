package com.ems.sign;

interface Inte {
    public abstract void m1();
}

interface H {
    void m3();
}

class E implements Inte {

    public void m1() {
        System.out.println("2ND INTERFACE");
    }

    class F {
        void m2() {
            System.out.println("3RD INTERFACE");
        }

        class G implements H {
            public void m3() {
                System.out.println("4TH INTER....");
            }
        }
    }

    public static void main(String[] args) {

        E e = new E();
        e.m1();

        
        E.F f = e.new F();
        f.m2();

        E.F.G g = f.new G();
        g.m3();
    }
}

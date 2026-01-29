package Inheritance;

public class MultilevelInher {
	public void m2() {
		System.out.println("Super");
	}
}

class C extends MultilevelInher {
	public C() {
		System.out.println("c class constructor 1st");
	}
	public void m1() {
		System.out.println("m1 1st time");
	}
}

class D extends C {
	public void m1() {
		System.out.println("m1 2nd  time");
	}

	public static void main(String[] args) {
		MultilevelInher m = new MultilevelInher();
		m.m2();

		C c = new C();
		c.m1();
		c.m2();

		D d = new D();
		d.m1();
		d.m2();

	}
}

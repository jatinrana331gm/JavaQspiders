package Revsion;

public class P1 {
public void m1() {
	System.out.println("wdscvtb");
	System.out.println();
}
public int  m1(int a,int b) {
	System.out.println(a+b);
return a+b;
}

public static String m1(String name) {
	System.out.println("wdes cds");
	System.out.println(name);
	return name;
}

public static void main(String[] args) {
	P1 p= new P1();
	p.m1();
	p.m1(23,56);
	P1.m1("reerrf");
}
}
package Encapsulations;

public class mAINEmployees {
public static void main(String[] args) {
	Employees e = new Employees();
	Employees e1=e;
	
	System.out.println(e);
	System.out.println(e1);
	
	System.out.println(e.hashCode());
	
	Employees e3 = new Employees();
	System.out.println(e1.hashCode());
	// Employees e2 =(Employees) e.clone();
	// System.out.println(e2);
	
	System.out.println(e.equals(e3));
}
}

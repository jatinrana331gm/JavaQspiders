package Inheritance.signup;

public class Signup {

	public Signup() {
		System.out.println("Default constructor");
	}
	
	 public Signup(String name, String phone) {
	        System.out.println("PARAMETERIZED CONSTRUCTOR CALLED");
	        System.out.println("Name: " + name);
	        System.out.println("Phone: " + phone);
	    }
	// constructor overloading
	 public Signup(String name, String add) {
		 System.out.println("Shalu" + " " + "edvdvdffv");
		 System.out.println("Name" + name);
		 System.out.println("add" + add);
	 }
	
	public static void m1() {
		System.out.println("STATIC METHDOS");
	}
	
	public void m2() {
System.out.println("NON STATIC METHODS");
	}
	
	public static int m3(int a,int b) {
		System.out.println(a+b);
		return a+b;
	}
	
	public String m4(String name, String phone) {
		System.out.println(name + "  " + phone);
	    return name + " " + phone;
	}

	
	public static void main(String[] args) {
		m1();

        Signup s = new Signup();

        s.m2();
        m3(24, 56);
        s.m4("Ronak", "8549565689");
        
//        Signup s2 = new Signup("Ronak", "8549565689");
        
        Signup s2 = new Signup("Raj", "9876543210");
        s2.m2();   
        Signup s3 = new Signup("Ra","ergertger");
        s3.m2();   


	}

}

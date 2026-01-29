package com.tcs.blinkit.home;

public class Home {
	
	public static void m1() {
		System.out.println("dfdt");
	}

	public  void m2() {
		System.out.println("non static");
	}
	
	protected static void m3() {
		System.out.println("1234");
	}
	
	public static void m6(int a,int b) {
		System.out.println(a+b);
	}
	
	public static void m7() {
		System.out.println("m7");
	}
	
	public static void main(String[] args) {
		m1();
    
		
	}

}

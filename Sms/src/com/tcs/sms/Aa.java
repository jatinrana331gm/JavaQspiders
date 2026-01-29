package com.tcs.sms;

public class Aa {

	public static void m1() {
		System.out.println("m1 here ");
	}
	public void m2() {
		System.out.println("m2");
	}
	
	public void m3() {
	System.out.println("M3 HERE");
		m2();
		m1();
	}

	public static void main(String[] args) {
	m1();
	Aa.m1();
	
	Aa a = new Aa();
	a.m2();
	a.m3();

	}

}

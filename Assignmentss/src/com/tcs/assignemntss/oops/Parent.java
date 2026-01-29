package com.tcs.assignemntss.oops;
// single level inherit
public class Parent {

	int a= 10;
	int b = 20;
	
	public void m1() {
		System.out.println("Parent");
	}
	
	public static void m3() {
		
	}
	
}
class Child extends Parent{
	
	int c = 10;
	int d=40;
	
	//2 only non static inherit 
	public void m2() {
		System.out.println("Child");
	}
 }


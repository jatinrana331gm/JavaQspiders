package com.tcs.amazon.order;

public class Calculator {

	public static void add(int n1,int n2) {
		System.out.println(n1+n2);
		System.out.println("2 value");
	}
	
	public int add(int n1,int n2,int n3) {
		System.out.println("3 value");
		System.out.println(n1+n2+n3);
	      return n1+n2+n3;
	      
	}
	
	public static void add(double n1,double n2) {
		System.out.println(n1+n2);
		System.out.println("double type");
	}
	
	
	public static void main(String[] args) {
		add(45, 97);
		Calculator a = new Calculator();
		a.add(2334, 55454,5656);
		add(23.3, 54.6);
		
	}
	
}

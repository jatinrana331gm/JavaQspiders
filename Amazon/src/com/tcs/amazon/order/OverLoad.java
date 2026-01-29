package com.tcs.amazon.order;

import com.tcs.amazon.home.*;
public class OverLoad {

	public static void add(int a, double b , String c) {
	System.out.println(a+b+c);
	}
	
	public static void area(int side) {
		System.out.println(side*side);
	}
	
	public static void area(int length , int breadth) {
		System.out.println(length * breadth);
	}
	
	//q.4
	public static void show() {
		System.out.println("hello");
	}
	
	public static void show(String name) { 
		System.out.println(name);
	}
	
	public static void show(int age) {
		System.out.println(age);
	}
	public static void main(String[]args) {
		
		add(23 , 10.5 , "rana");
		area(3);
		area(3,5);
		
		show();
		show("Ranaji");
		show(22);
		
		Home.m1();

	}
	
	
}


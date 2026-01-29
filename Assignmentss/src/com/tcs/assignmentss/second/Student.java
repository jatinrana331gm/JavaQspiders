package com.tcs.assignmentss.second;

public class Student {

	String name;
	int rol;
	
	Student(String name , int rol) {
		this.name = name;
		this.rol= rol;
	}
	public static void main(String[] args) {
	Student s1 = new Student("A",1);
	Student s2 = new Student("B",2);
      
	System.out.println(s1.name);
	System.out.println(s1.rol);
	
	System.out.println(s2.name);
	System.out.println(s2.rol);

	
	}

}

package com.tcs.assignementss.accessmodiifer;

public class Initalizers {
     int a;
     char c ='a';
	{
	int a=10;
	System.out.println("init 1");
}
 public Initalizers() {

System.out.println("constr");
}

 Initalizers(String c) {
	 System.out.println("Constr2");
 }
 
 Initalizers(boolean a) {
	 System.out.println("true");
 }

{
	System.out.println("init 2");
}

	public static void main(String[] args) {
		Initalizers i= new Initalizers();
		
	}

}

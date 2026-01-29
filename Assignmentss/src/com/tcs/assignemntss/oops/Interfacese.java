package com.tcs.assignemntss.oops;

public interface Interfacese{

	public static final int a = 10;
	public abstract void m1();
}
	
 abstract class B {
	
	 public void m2() {
		 System.out.println("m2");
	 }
	 
	 abstract void m3();              //concreatemethod
	 
}
 
 class C  extends B{
	 void m3() {
		                          //overriding
		 
	 }
	  
 }
 
  class D implements Interfacese {
	  public void m1() {
		  
	  }
	  
  }
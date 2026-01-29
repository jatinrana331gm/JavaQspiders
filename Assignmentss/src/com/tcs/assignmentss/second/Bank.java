package com.tcs.assignmentss.second;

public class Bank {

	public static void withdraw(double amount) {
		 System.out.println("Withdrawing ₹" + amount + " from Savings Account");	
	}
	
	public static void withdraw(double amount, String accountType) {
	        System.out.println("Withdrawing ₹" + amount + " from " + accountType + " Account");
	    }
	 
	public static void withdraw(double amount, int pin, int otp) {
	        System.out.println("Withdrawing ₹" + amount + " using PIN: " + pin + " and OTP: " + otp);
	    }
	 
	public static void main(String[] args) {
        
		withdraw(23.5);
		withdraw(24.7,"Savings");
		withdraw(99.1,2334,5679);
		
	}

}

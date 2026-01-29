package Strongno;
import java.util.Scanner;

public class PrimeNum {
	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the number : ");
		int fact =sc.nextInt();
		int count  = 0;
		for(int i=1;i<=fact;i++) {
			if(fact % i==0) {
				count  = count+1;
			}
		}
		if(count ==2) {
		System.out.println(fact + " is prime number");
		}
		else {
			System.out.println(fact + " is not a prime number");
		}
	}

}

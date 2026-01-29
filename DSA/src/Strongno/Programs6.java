package Strongno;

import java.util.Scanner;
class Programs6 {
public static void main(String[] args) {
	Scanner sc= new Scanner(System.in);
	int n=sc.nextInt();
	int x=n;
	
	int sum=0;
	
	while(n>0) {
		int digit =n%10;
		int fact =1;
		for(int i=1;i<=digit; i++) {
			fact =fact*i;
		}
		sum =sum+fact;
		n=n/10;
	}
if(sum==x) {
	System.out.println("strong");
}
else {
	System.out.println("not strong");
}
System.out.println(sum==x);
}
}

package Exponential;

public class ArmStrong {
    public static void main(String[] args) {

       int n=153;
       int count =0;
       int sum=0;
       int n1=n;
       int n2=n;
      
       
       while(n>0) {
    	   count++;
    	    n =n/10;
       }
       while(n1>0)  {
    	   int digit =n1 % 10;
           int ans= 1;
           for(int i =1;i<=count;i++) {
        	   ans= ans * digit;
        	   
           }
           sum=sum+ans;
           n1 = n1/10;
       }
       if(sum==n2) {
    	   System.out.println("Armstrong number");
       }
       else {
    	   System.out.println("Not Armstrong");
       }
    }
}

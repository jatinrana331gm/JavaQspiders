package FactorialNo;

public class P2 {
    public static void main(String[] args) {
        int n = 11;
        int sum=0;
        int pro = 0;
        while(n>0) {
            int rem = n%10;
            sum=sum+rem;
            pro=pro*sum;
            n = n/10;
        }
        if(pro == sum){
            System.out.println("spy");
        }
        else{
            System.out.println("not spy");
        }
    }
}

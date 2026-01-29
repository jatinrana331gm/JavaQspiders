package HCF;

import java.util.Scanner;

public class Hcf {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int num1 = sc.nextInt();

        System.out.print("Enter second number: ");
        int num2 = sc.nextInt();

        int result = m1(num1, num2);

        System.out.println("HCF is : " + result);
    }


    public static int m1(int num1, int num2) {

        while (num2 != 0) {      
            int temp = num2;
            num2 = num1 % num2;  
            num1 = temp;
        }

        return num1;
    }
}

// if number is divisible by 2 find out the sq. of no , if no. is divisible by 4 ,find the 4th power number else print number as it is. 

import java.util.Scanner;

class CheckCondition2 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = s.nextInt();

        if (num % 4 == 0) {
           s
            int result = num * num * num * num;
            System.out.println(num + " is divisible by 4. 4th power: " + result);
        } 
        else if (num % 2 == 0) {
            int result = num * num;
            System.out.println(num + " is divisible by 2. Square: " + result);
        } 
        else {
            System.out.println(num + " is not divisible by 2 or 4. Number as it is: " + num);
        }
    }
}

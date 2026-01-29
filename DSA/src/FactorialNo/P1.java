package FactorialNo;

public class P1 {
    public static void main(String[] args) {

        int number = 123;
        int temp = number;

        int sum = 0;
        int product = 1;

        while (temp > 0) {
            int digit = temp % 10;
            sum = sum + digit;
            product = product * digit;
            temp = temp / 10;
        }

        if (sum == product) {
            System.out.println(number + " is a Spy Number");
        } else {
            System.out.println(number + " is not a Spy Number");
        }
    }
}

//check the given character is upper case lower case special char digit char

import java.util.Scanner;

class CheckCondition {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter a character: ");
        char ch = s.next().charAt(0);

        if (ch >= 'A' && ch <= 'Z') {
            System.out.println(ch + " is an Uppercase letter.");
        } 
        else if (ch >= 'a' && ch <= 'z') {
            System.out.println(ch + " is a Lowercase letter.");
        } 
        else if (ch >= '0' && ch <= '9') {
            System.out.println(ch + " is a Digit.");
        } 
        else {
            System.out.println(ch + " is a Special character.");
        }
    }
}

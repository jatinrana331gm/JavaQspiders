// if char is upper print in lower case ,if char is lower case print in upper case ,if it is special 
// char print ASCII value , digit char is odd or even

import java.util.Scanner;

class CheckType {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter a character: ");
        char ch = s.next().charAt(0);

        if (ch >= 'A' && ch <= 'Z') {
            System.out.println("Uppercase letter");
        } 
        else if (ch >= 'a' && ch <= 'z') {
            System.out.println("Lowercase letter");
        } 
        else if (ch >= '0' && ch <= '9') {
            System.out.println("Digit");
        } 
        else {
            System.out.println("Special character");
        }
    }
}

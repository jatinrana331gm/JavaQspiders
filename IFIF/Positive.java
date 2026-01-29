import java.util.Scanner;

class Positive{
public static void main(String[]args){

Scanner s = new Scanner(System.in);
System.out.println("Enter any Character");

int num = s.nextInt();

if(num >0 ) {
System.out.println("Number is Positive");
}

if(num < 0 ) {
System.out.println("Number is not Positive");
}

}}
import java.util.Scanner;

class DivideBy7{
public static void main(String[]args){

Scanner s = new Scanner(System.in);
System.out.println("Enter any Character");

int num = s.nextInt();

if(num %7 == 0 ) {
System.out.println("number is Divide by 7");
}


if(num %7 != 0 ) {
System.out.println("number is not  Divide by 7");
}


}}
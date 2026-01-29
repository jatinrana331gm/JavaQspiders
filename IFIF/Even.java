import java.util.Scanner;

class Even{
public static void main(String[]args){

Scanner s = new Scanner(System.in);
System.out.println("Enter any Character");

int num = s.nextInt();

if(num %2 == 0 ) {
System.out.println("Number is even");
}


if(num %2 != 0 ) {
System.out.println("Number is not  even");
}


}}
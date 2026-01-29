import java.util.Scanner;

class DivideBy3{
public static void main(String[]args){

Scanner s = new Scanner(System.in);
System.out.println("Enter any Character");

int num = s.nextInt();

if(num %3 == 0 ) {
System.out.println("Divide by 3");
}

if(num %3 != 0 ) {
System.out.println("Divide by not  3");
}

}}
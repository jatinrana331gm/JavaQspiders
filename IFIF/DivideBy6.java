import java.util.Scanner;

class DivideBy6{
public static void main(String[]args){

Scanner s = new Scanner(System.in);
System.out.println("Enter any Character");

int num = s.nextInt();

if(num % 3 == 0 && num %2 ==0  ) {
System.out.println("Number is Divide by 6");
}

if(num % 3 != 0 && num %2 !=0  ) {
System.out.println("Number is not  Divide by 6");
}

}}
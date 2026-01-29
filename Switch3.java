import java.util.Scanner;
class Switch3{
public static void main(String[]args){
Scanner scan = new Scanner(System.in);

char c = scan.next().charAt(0);

switch(c) {
case 'a','o','u','i':
case 'e' :

System.out.println("vowel");
break;

case 'b','c','d': System.out.println("consonant");
break;

default :
System.out.println("invalid");

}
}
}
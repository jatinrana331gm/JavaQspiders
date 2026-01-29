import java.util.Scanner;

class Checks{
public static void main(String[]args){

Scanner s = new Scanner(System.in);
System.out.println("Enter any Character");

char Ch = s.next().charAt(0);

if ((Ch >='a' && Ch <='z' ) || (Ch >='A' && Ch <='Z')) {
System.out.println("Alphabet" );
}

else if ( Ch >='0' && Ch <='9' )    {
System.out.println("Number" );
}

else {
System.out.println("Special Character" );
}

}
}
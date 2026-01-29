import java.util.Scanner;

class VowelsConsonentGrouping {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter month number (1-12): ");
        char alpha = sc.next().charAt(0);

        switch(alpha)  {
case 'a' :
case 'e':
case 'i':
case 'o':
case 'u':


System.out.println("Enter letter is a vowels");
break;

case 'b' :
case 'c' :
case 'd' :
case 'f' :
case 'g' :
case 'h' :
case 'j' :
case 'k':
case 'l':
case 'm':
case 'n' :
case 'p':
case 'q' :
case 'r' :
case 's':
case 't':
case 'v':
case 'w':
case 'x' :
case 'y':
case 'z':

System.out.println("Enter letter is a consonent ");

break;

default :
System.out.println("invalid Vowels name");
}

}
}

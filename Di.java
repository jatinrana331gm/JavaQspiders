import java.util.Scanner;

class Di{
public static void main(String[]args){

Scanner s = new Scanner(System.in);
int numb = s.nextInt();

if ( numb %5 == 0 ){
System.out.println("lucky");
} else {
System.out.println("do nothing");
}

}
}
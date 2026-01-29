import java.util.Scanner;


class Iff{
public static void main(String[]args){



   Scanner s = new Scanner(System.in);

        System.out.print("Number: ");
        int numbers = s.nextInt();
int numb =(int) numbers;
s.nextLine();

System.out.println("Name: ");
String name = s.nextLine();


if(numb < 23 ||  name == "jatin"  )
        System.out.println("Number: " + numb + " " + name);
else{
System.out.println("Wrong name");
}





// int a =23;
// int b = 122;
// if(a < 24 && b > 124)
// System.out.println("a is less" +a);
// else{
// System.out.println("not greater" + a);
// }





}







}
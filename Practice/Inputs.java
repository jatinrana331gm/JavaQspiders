import java.util.Scanner;

class Inputs{
    public static void main(String[]args){
        Scanner s = new Scanner(System.in);

         System.out.print("Enter YOur string name : ");
        String name = s.nextLine();
        System.out.println("Your  String name is : " + " " +name);

         System.out.print("Enter YOur int number : ");
        int num = s.nextInt();
        System.out.println("int Numer is : " + ""  + num);

         System.out.print("Enter character : ");
        char ch = s.next().charAt(0);
        System.out.println("Character is  : " + ""  + ch);

         System.out.print("Enter YOur  float number : ");
        float fl = s.nextFloat();
        System.out.println("float no.  is : " + ""  + fl);

         System.out.print("Enter YOur long number : ");
        long l = s.nextLong();
        System.out.println("long Numer is : " + ""  + l);

         System.out.print("Enter double YOur number : ");
        double d = s.nextDouble();
        System.out.println("double Numer is : " + ""  + d);

         System.out.print("Enter YOur boolean value : ");
        boolean b = s.nextBoolean();
        System.out.println("boolean boolean is : " + ""  + b);
    }
}
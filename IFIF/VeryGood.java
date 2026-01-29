import java.util.Scanner;

class VeryGood {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter a number:");
        int Marks = s.nextInt();

        if (Marks >50 && Marks <75 ) {
            System.out.println("Grade very good");
        }
             if (Marks <50 || Marks >75 ) {
            System.out.println("Grade is not very good");
        }
    }
}

import java.util.Scanner;

class Student2 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter a number:");
        int Marks = s.nextInt();

        if (Marks >45 && Marks <50 ) {
            System.out.println("Grade Poor");
        }

            if (Marks <45 || Marks >50 ) {
            System.out.println("Grade is not  Poor");
        }

    }
}

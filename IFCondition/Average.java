import java.util.Scanner;

class Average {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter a number:");
        int Marks = s.nextInt();

        if (Marks >50 && Marks <60 ) {
            System.out.println("Grade Average");
        }
    }
}

import java.util.Scanner;

class NumberValid {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter a number:");
        int num = s.nextInt();

        if ( num > 0 && num <=5 ) {
            System.out.println("valid");
        }
    }
}

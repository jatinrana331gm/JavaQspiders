import java.util.Scanner;

class Greater10 {
    public static void main(String[] args) {

        Scanner s = new Scanner(System.in);
        System.out.println("Enter any number:");

        int num = s.nextInt();

        if (num > 10 ) {
            System.out.println("Number is greater than 10 ");
        }
             if ( num < 2) {
            System.out.println("Number is less than 2");
        }
    }
}

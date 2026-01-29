import java.util.Scanner;

class CheckDay {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter a number:");
        int Day = s.nextInt();

        if ( Day > 1 && Day <=7  ) {
            System.out.println("Day Number is valid ");
        }
    }
}

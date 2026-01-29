import java.util.Scanner;

class Greater {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = s.nextInt();

        if (num > -3) {
            System.out.println("Number is greater than -3");
        }

        if (num <= -3) {
            System.out.println("Number is not greater than -3");
        }
    }
}

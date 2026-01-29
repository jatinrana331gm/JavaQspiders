import java.util.Scanner;



class Less {
    public static void main(String[] args) {

        Scanner s = new Scanner(System.in);
        System.err.println("Enter Number :");
        int num = s.nextInt();

        if (num > 50) {
            System.out.println("Number is greater than 50");
        }

        if (num <= 50) {
            System.out.println("Not greater");
        }
    }
}

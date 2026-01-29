import java.util.Scanner;

class Pizza {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter a number:");
        int num = s.nextInt();

        if ( num == 1  ) {
            System.out.println("Pizza");
        }
    }
}

import java.util.Scanner;

class Less10 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter a number:");
        int num = s.nextInt();

        if (num <=10) {
            System.out.println("Number <= 10");
        }
    }
}

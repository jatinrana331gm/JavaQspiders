import java.util.Scanner;

class CheckDay {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter a day number: ");
        int day = s.nextInt();

        if (day >= 1 && day <= 7) {
            System.out.println("Day number is valid.");
        }

        if (day < 1 || day > 7) {
            System.out.println("Day number is not valid.");
        }
    }
}

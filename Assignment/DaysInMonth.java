// print no. of the day based on month no.(30,31)like.

import java.util.Scanner;

class DaysInMonth {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter month number (1-12): ");
        int month = s.nextInt();

        if (month == 1 || month == 3 || month == 5 || month == 7 || month == 8 || month == 10 || month == 12) {
            System.out.println("31 days");
        } 
        else if (month == 4 || month == 6 || month == 9 || month == 11) {
            System.out.println("30 days");
        } 
        else if (month == 2) {
            System.out.println("28 or 29 days (February)");
        } 
        else {
            System.out.println("Invalid month number! Please enter between 1 and 12.");
        }
    }
}

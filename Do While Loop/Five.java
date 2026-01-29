/* Q.4 
 5 5 5 55 5 5 5   PRINT USE */

import java.util.Scanner;

class Five {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number: ");
        int number = sc.nextInt();

        do {
            System.out.print(number + " ");
        } while (true);
    }
}

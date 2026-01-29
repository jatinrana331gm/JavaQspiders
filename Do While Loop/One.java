/* Q.3 
1
1
1
1
1
1.......     */

import java.util.Scanner;

class One {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number: ");    
        int number = sc.nextInt();

        do {
            System.out.println(number);
        } while (true);
    }
}

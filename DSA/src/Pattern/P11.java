//package Pattern;
//
//public class P11 {
//    public static void main(String[] args) {
//        int n = 5;  
//        int x=1;
//        for (int i = 1; i <= n; i++) {   
//            for (int j = 1; j <= i; j++) { 
//                System.out.print(x  +" ");
//                x=x+1;                  
//            }
//            System.out.println();
//        }
//    }
//}

// with scanner class 
package Pattern;

import java.util.Scanner;

public class P11 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of rows: ");
        int n = sc.nextInt();

        int x = 1;

        for (int i = 1; i <= n; i++) {   
            for (int j = 1; j <= i; j++) { 
                System.out.print(x + " ");
                x=x+1;
            }
            System.out.println();
        }
    }
}

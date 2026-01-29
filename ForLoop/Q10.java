// Q.10 3,9,27,81,........

import java.util.Scanner;

class Q10 {
    public static void main(String[] args) {
      
        int i = 3;
        for ( ; i <= 81;i = i * 3) {
            System.out.println(i);
            // i = i * 3;
        }
    }
}


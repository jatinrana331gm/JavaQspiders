// Q11. 5,25,125,625........


import java.util.Scanner;

class Q11 {
    public static void main(String[] args) {
        int i = 5;
        for (; i <= 625;i = i*5) {
            System.out.println(i);
            // i = i * 5;
        }
    }
}


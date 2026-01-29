// Q.10 3,9,27,81,........

 import java.util.Scanner;

class Q10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of terms: ");
        int n = sc.nextInt();

        int a = 3;
        int b = 1;

        do {
            System.out.print(a + " ");
            a = a * 3;
            b++;
        } while (b <= n);
    }
}


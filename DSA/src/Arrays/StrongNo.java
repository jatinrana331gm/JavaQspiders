package Arrays;

public class StrongNo {
    public static void main(String[] args) {
        int[] a = {1, 2, 145, 123, 5};

        for (int n : a) {
            int temp = n, sum = 0;

            while (temp > 0) {
                int digit = temp % 10;
                int fact = 1;
                for (int i = 1; i <= digit; i++) {
                    fact *= i;
                }
                sum += fact;
                temp /= 10;
            }

            if (sum == n) {
                System.out.print(n + " ");
            }
        }
    }
}

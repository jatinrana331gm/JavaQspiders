package Arrays;

public class PrimeNumbers {
    public static void main(String[] args) {
    	int[] a = {2, 3, 4, 5, 6, 7};

        for (int i = 0; i < a.length; i++) {
            int n = a[i];
            int count = 0;

            for (int j = 1; j <= n; j++) {
                if (n % j == 0) {
                    count++;
                }
            }

            if (count == 2) {
                System.out.print(n + " ");
            }
        }
    }
}

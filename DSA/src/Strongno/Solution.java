package Strongno;

class Solution {
    static int isStrong(int N) {
        int temp = N;
        int sum = 0;

        while (temp > 0) {
            int digit = temp % 10;
            sum += factorial(digit);
            temp /= 10;
        }

        if (sum == N) return 1;
        return 0;
    }

    static int factorial(int n) {
        int fact = 1;
        
        for (int i = 1; i <= n; i++) {
            fact *= i;
        }
        return fact;
    }

    public static void main(String[] args) {
        int N = 145;
        System.out.println(isStrong(N));  
    }
}

package Arrays;

public class ArmstrongNo {
public static void main(String[] args) {
	int[] a = {0, 1, 153, 370, 371, 407};


	for (int i = 0; i < a.length; i++) {
	    int n = a[i], temp = n, sum1 = 0;
	    while (temp > 0) {
	        int d = temp % 10;
	        sum1 += d * d * d;
	        temp /= 10;
	    }
	    if (sum1 == n)
	        System.out.print(n + " ");
	}

}
}
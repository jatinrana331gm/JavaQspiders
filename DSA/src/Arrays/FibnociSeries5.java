package Arrays;

public class FibnociSeries5 {
public static void main(String[] args) {
	int[] f = new int[5];
	f[0] = 0;
	f[1] = 1;

	for (int i = 2; i < 5; i++) {
	    f[i] = f[i-1] + f[i-2];
	}

	for (int i = 0; i < f.length; i++)
	    System.out.print(f[i] + " ");

}
}

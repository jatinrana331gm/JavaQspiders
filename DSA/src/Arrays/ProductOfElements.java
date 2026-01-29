package Arrays;

public class ProductOfElements {
public static void main(String[] args) {
	int[] a = {10, 15, 20, 25, 30};
	int product = 1;
	for (int i = 0; i < a.length; i++) {
	    product *= a[i];
	}
	System.out.println(product);

}
}

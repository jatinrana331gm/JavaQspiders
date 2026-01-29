package Arrays;

public class FirstHalfElement {
public static void main(String[] args) {
	int[] a = {10, 15, 20, 25, 30};
	for (int i = 0; i < a.length / 2; i++) {
	    System.out.print(a[i] + " ");
	}
	
	System.out.println();
	// second half of element
	for (int i = a.length / 2; i < a.length; i++) {
	    System.out.print(a[i] + " ");
	}


}
}

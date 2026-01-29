package Arrays;

public class EvenIndex {
public static void main(String[] args) {
	int[] a = {10, 15, 20, 25, 30};
	for (int i = 0; i < a.length; i++) {
	    if (i % 2 == 0) {
	        System.out.print(a[i] + " ");
	    }
	}

}
}

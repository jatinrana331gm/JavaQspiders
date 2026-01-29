package Pattern;
//

//public class Gap2DecresePatetern {
//	public static void main(String[] args) {
//
//		int n = 7;
//		for (int i = 1; i <= n; i++) {
//
//			for (int j = n; j <= n; j++) {
//				System.out.print("i" + "  ");
//			}
//
//			System.out.println(" ");
//		}
//
//	}
//}
class Gap2DecresePatetern {
	public static void main(String[] args) {

		int m = 4;

		for (int i = 0; i < m; i++) {

			for (int s = 0; s < i; s++) {
				System.out.print(" ");
			}

			// numbers → (2*m - 2*i - 1)
			for (int j = 1; j <= (2 * m - 2 * i - 1); j++) {
				System.out.print(j + " ");
			}

			System.out.println();
		}
	}
}

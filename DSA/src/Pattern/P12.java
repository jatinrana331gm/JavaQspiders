//package Pattern;
//
//public class P12 {
//    public static void main(String[] args) {
//        int n = 4;
//
//        for (int i = 1; i <= n; i++) {
//            for (int j = 1; j <= n - i; j++) {
//                System.out.print("  ");
//            }
//
//            if (i == 1) {
//
//                System.out.print("1");
//            }
//            else if (i == 2) {
//            System.out.print("2 1");
//            }
//            else if (i == 3) {
//              
//                System.out.print("1 2 3");
//            }
//            else if (i == 4) {
//                
//                System.out.print("4 3 2 1");
//            }
//
//            System.out.println();
//        }
//    }
//}



package Pattern;

public class P12 {
    public static void main(String[] args) {

        int rows = 4;   

        for (int i = 1; i <= rows; i++) {
            for (int s = 1; s <= rows - i; s++) {
                System.out.print("  ");
            }
 
            if (i % 2 == 0) {
              
                for (int num = i; num >= 1; num--) {
                    System.out.print(num + " ");
                }
            } else {
             
                for (int num = 1; num <= i; num++) {
                    System.out.print(num + " ");
                }
            }

            System.out.println();
        }
    }
}

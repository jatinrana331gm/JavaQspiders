//package Arrays;
//public class Max2ndElement {
//    public static void main(String[] args) {
//        int[] arr = {1, 7, 8, 12, 4, 3, 17, 6};
//
//        int max = arr[0];
//        int secondMax = arr[0];
//
//        for (int i = 1; i < arr.length; i++) {
//            if (arr[i] > max) {
//                max = arr[i];
//            }
//        }
//        for (int i = 0; i < arr.length; i++) {
//            if (arr[i] != max && arr[i] > secondMax) {
//                secondMax = arr[i];
//            }
//        }
//        System.out.println("Maximum: " + max);
//        System.out.println("Second Maximum: " + secondMax);
//    }
//}
package Arrays;
public class Max2ndElement {
    public static void main(String[] args) {
        int[] arr = {1, 7, 8, 12, 4, 3, 17, 6};

        int max = arr[0];
        int secondMax = arr[0];

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                secondMax = max;
                max = arr[i];
            } 
            else if (arr[i] > secondMax && arr[i] != max) {
                secondMax = arr[i];
            }
        }

        System.out.println("Maximum: " + max);
        System.out.println("Second Maximum: " + secondMax);
    }
}
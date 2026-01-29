//package Arrays;
//
//public class Sorting {
//    public static void main(String[] args) {
//        int[] arr = {4, 3, 5, 1, 2, 3};
//
//        for (int i = 0; i < arr.length; i++) {
//            for (int j = i + 1; j < arr.length; j++) {
//                if (arr[i] > arr[j]) {
//                    int temp = arr[i];
//                    arr[i] = arr[j];
//                    arr[j] = temp;
//                }
//            }
//        }
//
//        // print sorted array
//        for (int i = 0; i < arr.length; i++) {
//            System.out.print(arr[i] + " ");
//        }
//    }
//}




//package Arrays;
//
//import java.util.Arrays;
//
//public class Sorting {
//    public static void main(String[] args) {
//        int[] arr = {4, 3, 5, 1, 2, 3};
//
//        Arrays.sort(arr);
////      System.out.println(Arrays.toString(arr));
//        for (int i : arr)
//            System.out.println(i);
//    }
//}


package Arrays;

public class Sorting {
    public static void main(String[] args) {
//        int[] arr = {4, 3, 5, 1, 2, 3};
//    	int [] arr = {7,4,8,6,3,12,1};
    	int [] arr = {9,4,3,7,3,0,-1};
for(int i=0; i<arr.length;i++) {
	for(int j=0;j<arr.length -1 ; j++ ) {
		if (arr[j] > arr[j+1]) {
			int temp = arr[j];
			arr[j] = arr[j+1];
			arr[j+1] = temp;
		}
	} 
}
for (int i : arr)
  System.out.print(i + " " );
    }
}
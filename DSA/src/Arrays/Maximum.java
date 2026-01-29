package Arrays;

public class Maximum {
public static void main(String[] args) {
	int[] arr = {1,7,8,12,4,3,17,6};

     int max = arr[0];   

     for (int i = 1; i < arr.length; i++) {
         if (arr[i] > max) {
             max = arr[i];
         }
     }

     System.out.print("Maximum element: " + max);
	
 }
	
}

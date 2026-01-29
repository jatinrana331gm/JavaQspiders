package Arrays;

public class Minimum {
public static void main(String[] args) {
	int[] arr = {1,7,8,12,4,3,17,6};

     int min = arr[0];   

     for (int i = 1; i < arr.length; i++) {
         if (arr[i] < min) {
             min = arr[i];
         }
     }

     System.out.print("Minimum element: " + min);
	
 }
	
}

package Arrays;

public class Array1 {
public static void main(String[] args) {
	int [] arr = {10,20,30,40,50};
//	System.out.println(arr[2]);
//	arr[3] = 60;
//	System.out.println(arr[3]);
//	System.out.println(arr[0]);
//	System.out.println(arr.length);
	
	// display all the array
	for(int i=0;i< arr.length ;i++) {
		System.out.print(arr[i] + " ");
	}
	
	System.out.println();
	// reverse the array
	for (int j = arr.length-1 ; j >= 0; j--) {
	    System.out.print(arr[j] + " ");
	}
	}
}


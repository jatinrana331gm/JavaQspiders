package Arrays;

public class Min2ndElement {
    public static void main(String[] args) {
        int[] arr = {1, 7, 8, 12, 4, 3, 17, 6};

        int min = arr[0];
        int secondMin = Integer.MAX_VALUE;

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < min) {
                secondMin = min;
                min = arr[i];
            }
            else if (arr[i] > min && arr[i] < secondMin) {
                secondMin = arr[i];
            }
        }

        System.out.println("Minimum: " + min);
        System.out.println("Second Minimum: " + secondMin);
    }
}
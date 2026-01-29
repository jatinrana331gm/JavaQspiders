import java.util.Scanner;

class Greater50 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter a number:");
        int num = s.nextInt();

        if (num > 50 && num < 150) {
            System.out.println("Number is between 50 and 150");
        }
           if (num < 50 ||  num > 150) {
            System.out.println("Number is not between 50 and 150");
        }
        
    }
}

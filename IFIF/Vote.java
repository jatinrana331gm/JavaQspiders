import java.util.Scanner;

class Vote {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter a number:");
        int age = s.nextInt();

        if (age >=18) {
            System.out.println("Person is eligible to vote");
        }   
         if (age !=18) {
            System.out.println("Person is not eligible to vote");
        }

    }
}

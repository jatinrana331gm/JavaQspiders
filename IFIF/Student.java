import java.util.Scanner;

class Student {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter a number:");
        int Marks = s.nextInt();

        if (Marks >=45  ) {
            System.out.println("Marks is 45 or above");
        }
           if (Marks <=45  ) {
            System.out.println("Marks is not  45 or above");
        }
    }
}

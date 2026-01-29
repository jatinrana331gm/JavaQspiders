import java.util.Scanner;

class Less10 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter a number:");
        int num = s.nextInt();

        if (num <=10) {
            System.out.println("Number is less than or equal to  10");
        }
          if (num >=10) {
            System.out.println("Number is not less than or equal to  10");
        }

    }
}

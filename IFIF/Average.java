import java.util.Scanner;

class Average {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter marks:");
        int Marks = s.nextInt();

        if (Marks > 50 && Marks < 60) {
            System.out.println("Grade: Average");
        }

        if (Marks <= 50 || Marks >= 60) {
            System.out.println("Grade: Not Average");
        }
    }
}

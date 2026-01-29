import java.util.Scanner;          

class Tasks {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        System.out.println("Enter first number:");
        int n1 = s.nextInt();

        System.out.println("Enter second number:");
        int n2 = s.nextInt();

        System.out.println("Select an operation:");
        System.out.println("1. Addition");
        System.out.println("2. Subtraction");
        System.out.println("3. Multiplication");
        System.out.println("4. Division");

        int choice = s.nextInt();

        switch (choice) {
            case 1:
                System.out.println("Result: " + (n1 + n2));
                break;
            case 2:
                System.out.println("Result: " + (n1 - n2));
                break;
            case 3:
                System.out.println("Result: " + (n1 * n2));
                break;
            case 4:
                if (n2 != 0) {
                    System.out.println("Result: " + ((double)n1 / n2));
                } else {
                    System.out.println("Division by zero is not allowed.");
                }
                break;
            default:
                System.out.println("Please enter valid input");
        }

        s.close();
    }
}

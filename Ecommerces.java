import java.util.Scanner;

class Ecommerces {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your name: "); 
        String names = sc.nextLine(); 

        System.out.println("Your name is: " + names);

        sc.close(); 
    }
}

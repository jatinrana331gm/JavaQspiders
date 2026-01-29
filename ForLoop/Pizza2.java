import java.util.Scanner;

class Pizza2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice = 1;

        while (choice == 1) {
            System.out.println("=== Welcome to Dominus Pizza ===");

            // Collect customer details
            System.out.print("Enter your Name: ");
            String name = scanner.nextLine();

            System.out.print("Enter your Phone Number: ");
            String phone = scanner.nextLine();

            System.out.print("Enter your Address: ");
            String address = scanner.nextLine();

            // Location selection
            System.out.println("\nSelect your Location:");
            System.out.println("Enter 1 for Gurugram");
            System.out.println("Enter 2 for Noida");
            System.out.println("Enter 3 for Delhi");
            System.out.println("Enter 4 to Exit");

            int locationChoice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (locationChoice) {
                case 1:
                    System.out.println("Welcome to Dominus Gurugram");
                    break;
                case 2:
                    System.out.println("Welcome to Dominus Noida");
                    break;
                case 3:
                    System.out.println("Welcome to Dominus Delhi");
                    break;
                case 4:
                    System.out.println("Thank you! Exiting...");
                    choice = 0;
                    continue; // Exit the loop
                default:
                    System.out.println("Please select a valid option");
                    continue; // Restart the loop
            }

            // Pizza type selection
            System.out.println("\nSelect Pizza Type:");
            System.out.println("Enter 1 for Veg Pizza");
            System.out.println("Enter 2 for Non-Veg Pizza");
            int pizzaTypeChoice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            String pizzaType = "";
            if (pizzaTypeChoice == 1) {
                pizzaType = "Veg Pizza";
                System.out.println("You have Selected Veg Pizza");
            } else if (pizzaTypeChoice == 2) {
                pizzaType = "Non-Veg Pizza";
                System.out.println("You have Selected Non-Veg Pizza");
            } else {
                System.out.println("Invalid choice for pizza type");
                continue; // Restart the loop
            }

            // Pizza flavor selection
            System.out.println("\nSelect Pizza Flavor:");
            System.out.println("1. Onion Pizza - ₹150");
            System.out.println("2. Tomato Pizza - ₹200");
            System.out.println("3. Corn Pizza - ₹250");
            int flavorChoice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            String flavor = "";
            int price = 0;
            switch (flavorChoice) {
                case 1:
                    flavor = "Onion Pizza";
                    price = 150;
                    break;
                case 2:
                    flavor = "Tomato Pizza";
                    price = 200;
                    break;
                case 3:
                    flavor = "Corn Pizza";
                    price = 250;
                    break;
                default:
                    System.out.println("Select valid option");
                    continue; // Restart the loop
            }

            System.out.println("\nOrder Summary:");
            System.out.println("Customer Name: " + name);
            System.out.println("Phone Number: " + phone);
            System.out.println("Address: " + address);
            System.out.println("Location: " + (locationChoice == 1 ? "Gurugram" : locationChoice == 2 ? "Noida" : "Delhi"));
            System.out.println("Pizza Type: " + pizzaType);
            System.out.println("Flavor: " + flavor);
            System.out.println("Price: ₹" + price);

            System.out.println("\nWould you like to place another order? (Enter 1 to continue, 0 to exit):");
            choice = scanner.nextInt();
            scanner.nextLine(); // consume newline
        }

        System.out.println("Thank you for visiting Dominus Pizza!");
        scanner.close();
    }
}
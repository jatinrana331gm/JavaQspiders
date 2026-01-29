// import java.util.Scanner;

// class Task {
//     public static void main(String[] args) {
//         System.out.println("===== Welcome to Rana Dairy Farm =====");
//         System.out.println("Choose one option from the menu below:");
//         System.out.println("1. Cow Milk");
//         System.out.println("2. Buffalo Milk");
//         System.out.println("3. Mix Milk");
//         System.out.println("4. Milk Products");
//         System.out.println("5. Cow & Buffalo Business");
//         Scanner s = new Scanner(System.in);
//         System.out.print("Enter your choice (1-5): ");
//         int select = s.nextInt();
//         System.out.println("\nYour choice is: " + select);
//         switch (select) {
//             case 1:
//                 System.out.println("You selected Cow Milk.");
//                 break;
//             case 2:
//                 System.out.println("You selected Buffalo Milk.");
//                 break;
//             case 3:
//                 System.out.println("You selected Mix Milk.");
//                 break;
//             case 4:
//                 System.out.println("You selected Milk Products.");
//                 break;
//             case 5:
//                 System.out.println("You selected Cow & Buffalo Business.");
//                 break;
//             default:
//                 System.out.println("Invalid choice! Please enter a number between 1 and 5.");
//                 break;
//         }
//     }
// }
// import java.util.Scanner;

// class Task {

//     public static void main(String[] args) {

       
//         Scanner s = new Scanner(System.in);

//          while (true) {
//         System.out.println("===== Welcome to Rana Dairy Farm =====");
//         System.out.println("Choose one option from the menu below:");
//         System.out.println("1. Cow Milk");
//         System.out.println("2. Buffalo Milk");
//         System.out.println("3. Mix Milk");
//         System.out.println("4. Milk Products");
//         System.out.println("5. Cow & Buffalo Business");

//         System.out.print("\nEnter your choice (1-5): ");
//         int select = s.nextInt();

//         System.out.println("\nYour choice is: " + select);

//         switch (select) {
//             case 1:
//                 System.out.println("You selected Cow Milk.");
//                 break;

//             case 2:
//                 System.out.println("You selected Buffalo Milk.");
//                 break;

//             case 3:
//                 System.out.println("You selected Mix Milk.");
//                 break;

//             case 4:
//                 System.out.println("You selected Milk Products.");
//                 System.out.println("\nAvailable Milk Products:");
//                 System.out.println("  1. Butter");
//                 System.out.println("  2. Paneer");
//                 System.out.println("  3. Ghee");
//                 System.out.println("  4. Curd");
//                 System.out.println("  5. Ice Cream");

//                 System.out.print("\nEnter your product choice (1-5): ");
//                 int product = s.nextInt();

//                 switch (product) {
//                     case 1:
//                         System.out.println("You selected Butter.");
//                         break;
//                     case 2:
//                         System.out.println("You selected Paneer.");
//                         break;
//                     case 3:
//                         System.out.println("You selected Ghee.");
//                         break;
//                     case 4:
//                         System.out.println("You selected Curd.");
//                         break;
//                     case 5:
//                         System.out.println("You selected Ice Cream.");
//                         break;
//                     default:
//                         System.out.println("Invalid product choice! Please enter 1-5.");
//                         break;
//                 }
//                 break;

//             case 5:
//                 System.out.println("You selected Cow & Buffalo Business.");
//                 break;

//             default:
//                 System.out.println("Invalid main choice! Please enter a number between 1 and 5.");
//                 break;
//         }

//     }
// }
// }


import java.util.Scanner;

class Task {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        double totalBill = 0;

        while (true) {
            System.out.println("\n===== Welcome to Rana Dairy Farm =====");
            System.out.println("Choose one option from the menu below:");
            System.out.println("1. Cow Milk (₹60/L)");
            System.out.println("2. Buffalo Milk (₹70/L)");
            System.out.println("3. Mix Milk (₹65/L)");
            System.out.println("4. Milk Products");
            System.out.println("5. Exit");

            System.out.print("\nEnter your choice (1-5): ");
            int select = s.nextInt();

            if (select == 5) {
                System.out.println("\n===== BILL SUMMARY =====");
                System.out.println("Total Amount: ₹" + totalBill);
                System.out.println("Thank you for visiting Rana Dairy Farm! 🐄");
                break;
            }

            double price = 0;
            double qty = 0;

            switch (select) {
                case 1:
                    price = 60;
                    System.out.print("Enter quantity (in litres): ");
                    qty = s.nextDouble();
                    totalBill += price * qty;
                    System.out.println("Added " + qty + "L Cow Milk – ₹" + (price * qty));
                    break;

                case 2:
                    price = 70;
                    System.out.print("Enter quantity (in litres): ");
                    qty = s.nextDouble();
                    totalBill += price * qty;
                    System.out.println("Added " + qty + "L Buffalo Milk – ₹" + (price * qty));
                    break;

                case 3:
                    price = 65;
                    System.out.print("Enter quantity (in litres): ");
                    qty = s.nextDouble();
                    totalBill += price * qty;
                    System.out.println("Added " + qty + "L Mix Milk – ₹" + (price * qty));
                    break;

                case 4:
                    System.out.println("\nAvailable Milk Products:");
                    System.out.println("  1. Butter (₹120/kg)");
                    System.out.println("  2. Paneer (₹300/kg)");
                    System.out.println("  3. Ghee (₹500/L)");
                    System.out.println("  4. Curd (₹80/kg)");
                    System.out.println("  5. Ice Cream (₹150/kg)");

                    System.out.print("\nEnter your product choice (1-5): ");
                    int product = s.nextInt();

                    switch (product) {
                        case 1:
                            price = 120;
                            System.out.print("Enter quantity (in kg): ");
                            qty = s.nextDouble();
                            totalBill += price * qty;
                            System.out.println("Added " + qty + "kg Butter – ₹" + (price * qty));
                            break;
                        case 2:
                            price = 300;
                            System.out.print("Enter quantity (in kg): ");
                            qty = s.nextDouble();
                            totalBill += price * qty;
                            System.out.println("Added " + qty + "kg Paneer – ₹" + (price * qty));
                            break;
                        case 3:
                            price = 500;
                            System.out.print("Enter quantity (in litres): ");
                            qty = s.nextDouble();
                            totalBill += price * qty;
                            System.out.println("Added " + qty + "L Ghee – ₹" + (price * qty));
                            break;
                        case 4:
                            price = 80;
                            System.out.print("Enter quantity (in kg): ");
                            qty = s.nextDouble();
                            totalBill += price * qty;
                            System.out.println("Added " + qty + "kg Curd – ₹" + (price * qty));
                            break;
                        case 5:
                            price = 150;
                            System.out.print("Enter quantity (in kg): ");
                            qty = s.nextDouble();
                            totalBill += price * qty;
                            System.out.println("Added " + qty + "kg Ice Cream – ₹" + (price * qty));
                            break;
                        default:
                            System.out.println("Invalid product choice!");
                            break;
                    }
                    break;

                default:
                    System.out.println("Invalid choice! Please enter a number between 1 and 5.");
                    break;
            }
        }

    }
}

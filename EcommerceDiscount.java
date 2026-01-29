
import java.util.Scanner;

class EcommerceDiscount {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your age: ");
        int age = sc.nextInt();

        System.out.print("Enter total purchase price: ");
        double totalPrice = sc.nextDouble();

        double discount = 0.0;  
        double finalPrice = totalPrice; 


        if (age >= 13 && age <= 19) {  
            discount = totalPrice * 0.05;  
            finalPrice = totalPrice - discount;

            if (finalPrice > 5000) { 
                double extraDiscount = finalPrice * 0.05;
                discount += extraDiscount;
                finalPrice -= extraDiscount;
            }

        } else if (age >= 20 && age <= 29) {  
            discount = totalPrice * 0.06;   
            finalPrice = totalPrice - discount;

            if (finalPrice > 4000) { 
                double extraDiscount = finalPrice * 0.06;
                discount += extraDiscount;
                finalPrice -= extraDiscount;
            }

        } else if (age > 29) {  
            discount = totalPrice * 0.15;  
            finalPrice = totalPrice - discount;
        }

        System.out.println("\n--- Purchase Summary ---");
        System.out.println("Total Price Before Discount : " + totalPrice);
        System.out.println("Discounted Amount           : " + discount);
        System.out.println("Total Price After Discount  : " + finalPrice);

        sc.close();
    }
}

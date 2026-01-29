import java.util.Scanner;

class Pizza{
public static void main(String[]args)   {

int choice = 1;
while (choice == 1) { 

System.out.println("=== Welcome to Dominus Pizza ===");


Scanner si = new Scanner(System.in);
System.out.print("Enter your Name: ");  
String name = si.nextLine();
System.out.print("Enter your Phone Number: ");
String phone = si.nextLine();
System.out.print("Enter your Address: ");
String address = si.nextLine();

System.out.println("Welcome to Dominus Pizza");
System.out.println("Enter 1 for Gurugram");
System.out.println("Enter 2 for Noida");
System.out.println("Enter 3 for Delhi");
System.out.println("Enter 4 for Exit");


Scanner s = new Scanner(System.in);
int i =s.nextInt();

switch(i) {
case 1:
System.out.println("Welcome to Dominus Gurugram");
break;
case 2:
System.out.println("Welcome to Dominus Noida");
break;
case 3:
System.out.println("Welcome to Dominus Delhi");
break;
default:
System.out.println("Please select a valid option");
break;
}

System.out.println("Enter 1 for Veg Pizza");
System.out.println("Enter 1 for Non Veg Pizza");

Scanner a = new Scanner(System.in);
int b = s.nextInt();

switch(b) {
case 1 :
System.out.println("You have Selected Veg Pizza");
break;
case 2:
System.out.println("You have Selected Non Veg Pizza");
break;
default:
System.out.println("Choose a valid option");
break;
}

System.out.println("Select 1 for Onion Pizza");
System.out.println("Select 2 for Tomato Pizza");
System.out.println("Select 3 for Corn Pizza");

Scanner d = new Scanner(System.in);
int e = d.nextInt();

switch(e) {
case 1:
System.out.println("You have Selected Onion Pizza and its Price is ₹150");
break;
case 2:
System.out.println("You have Selected Tomato Pizza and is Price is ₹200");
break;
case 3:
System.out.println("You have Selected Corn Pizza and its Price is ₹250");
break;
default:
System.out.println("Select valid option");
break;
}}
}}
import java.util.Scanner;

class Form{
public static void main(String[]args){

   Scanner s = new Scanner(System.in);

        System.out.print("Full Name: ");
        String name = s.nextLine();
        System.out.println("Name: " + name);


        String phone = s.nextLine();
        System.out.println("Phone: " + phone);

    
        String birth = s.nextLine();
        System.out.println("DOB: " + birth);

        
        String gender = s.nextLine();
        System.out.println("Gender: " + gender);


       
        String user_name = s.nextLine();
        System.out.println("Username: " + user_name);

               String pass = s.nextLine();
        System.out.println("Password: " + pass);

      
        String address = s.nextLine();
        System.out.println("Address: " + address);

String city = s.nextLine();
System.out.println("City : " + city);

String state = s.nextLine();
System.out.println("State : " + state);



                String country = s.nextLine();
        System.out.println("Country: " + country);


      
        String pin = s.nextLine();
        System.out.println("Pincode: " + pin);


}
}
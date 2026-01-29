package Encapsulations;

public class mAinAssignment1 {
public static void main(String[] args) {
	 Assignment1 a1 = new Assignment1();
     a1.setSid(101);
     a1.setEmail("abc@gmail.com");
     a1.setMobile(9876543210L);
     a1.setClasses("Java");
     a1.setFees(5000);

     System.out.println(a1);  // calls toString()

     Assignment1 a2 = new Assignment1();
     a2.setSid(101);
     a2.setEmail("abc@gmail.com");
     a2.setMobile(9876543210L);
     a2.setClasses("Java");
     a2.setFees(5000);

     System.out.println(a1.equals(a2)); // true
     System.out.println(a1.hashCode());
     System.out.println(a2.hashCode());
 }

}


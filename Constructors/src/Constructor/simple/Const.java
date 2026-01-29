package Constructor.simple;

public class Const {

    int age = 24;
    String name = "Vishal";
    String names;
    String email ;
    
    // this ka sath use 
    double rate ;
   int price;

    // Default constructor (no void)
    public Const() {
        System.out.println(age);
        System.out.println(name);
    }
    public Const(String name) {
        System.out.println(name);
    }
    
    // methods use
    
    public static void m1( ) {
    System.out.println("fgerggfb");
    }
    
    // this ka use as a parameter ma
    public Const(double rate,int price) {
    	this.rate = rate;
    	this.price=price;
    	System.out.println("rate is " + " "+ rate + " " + "price is " + " " + price);
    }
    
    public Const(String names,String email) {
    	this.names = names;
    	this.email = email;
    }
    
    public static void main(String[] args) {
        Const c = new Const(); // Constructor called automatically
        Const c1 = new Const("Raju");  // Correct way
m1();

Const C3 = new Const(3445.4,45);
Const C4 = new Const("Raman","rana331@gmail.com");
    }
}

package concepts3;
interface Animal {      // Interface
    void sound();     //abstract method
    void eat();
    void rush();
}

class Dog implements Animal {   // Child class implements interface
 
    public void sound() {            //use abstract method here in methods
        System.out.println("Dog: BOW BOW");
    }

    public void eat() {
        System.out.println("Dog eats bones");
    }
    public void rush() {
	System.out.println("rush ");
}
    public void m1() {                 //call only by class name not for interface 
    	System.out.println("m1");
    }


    public static void main(String[] args) {

        Animal a = new Dog();           // use first interface name , then variable = new class 
        a.sound();                        //interface abstract method call here
        a.eat();
        a.rush();
        
        Dog d = new Dog();
        d.m1();
    }
}

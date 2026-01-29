class Customer{

public String name="Rohit";
public static int id=201;
public String email;
public static char gender='M';

private String address;
private  long phoneNo=9123456784L;
private  String dob="1 Jan 2000";
private static String paymentMethod = "Cash";

protected static double height = 5.11;
protected String regDate = "01-Jan-2000";
protected double customerBalance =599.1;
protected  int order;

String joinDate ;
static int CartItem = 22;
double totalAmount = 4999.1;
static double salary;


public static void hey(){
System.out.println(new Customer().name);
}

public void bye(){
System.out.println(gender);
}


private static void welcome(){
System.out.println(new Customer().dob);
}
private  void task(){
System.out.println(new Customer().phoneNo);
}


protected  static void  health(){
System.out.println(height);
}
protected  static void  task2(){
System.out.println(new Customer().order);
}


static void cartItems(){
System.out.println("Camera");
System.out.println("Laptop");
System.out.println(salary);
}

 void pay(){
System.out.println(CartItem);
}



public static void main(String [] args){

new Customer();     
new Customer();

System.out.println(new Customer().name);
System.out.println(new Customer().address);
System.out.println(new Customer().id);

Customer a=new Customer();
Customer b=new Customer();
Customer c=new Customer();
Customer d=new Customer();
Customer e=new Customer();

System.out.println(a);
System.out.println(b);
System.out.println(c);
System.out.println(d);
System.out.println(e);
System.out.println(gender);

System.out.println(c.phoneNo);
System.out.println(d.dob);
a.hey();
b.bye();
c.welcome();
d.task();
e.health();
a.task2();
b.cartItems();
c.pay();
d.m3();


}

public void m3() {
System.out.println("Outputs are................");
System.out.println(name);
System.out.println(id);
pay();
hey();
task2();

}

}
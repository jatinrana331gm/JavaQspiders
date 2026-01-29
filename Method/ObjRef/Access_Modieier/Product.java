class Product{

public static String name="Laptops";
public String quality="Very Good";
public int id=401;
public static String brand="Sony";

protected int quantity=20;
protected double price=590000;
protected double discount;
protected static String category="Electronics Items";

private static String warranty = "2 Years"; 
private String seller = "ABC Mobiles"; 
private int stockId = 101; 
private static double profitMargin = 5000;

static boolean available = true;
static double tax = 18.0; 
int warehouseNo = 3;             
String location = "Bangalore"; 


public static void name(){
System.out.println(new Product().name);
}

public void id(){
System.out.println(new Product().id);
}

private static void warranty(){
System.out.println(new Product().warranty);
}
private  void seller(){
System.out.println(new Product().seller);
}

protected  static void  category(){
System.out.println(new Product().category);
}
protected  void  price(){
System.out.println(new Product().price);
}

static void available(){
System.out.println(new Product().available);
System.out.println(new Product().tax);
}

 void location(){
System.out.println(new Product().location);
System.out.println(new Product().warehouseNo);
}


public static void main(String [] args){

new Product();
new Product();

System.out.println(new Product());
System.out.println(new Product().quality);
System.out.println(new Product().id);
System.out.println(new Product().price);
System.out.println(new Product().discount);


Product a=new Product();
Product b=new Product();
Product c=new Product();
Product d=new Product();
Product e=new Product();

System.out.println(a);
System.out.println(a.discount);
System.out.println(brand);
System.out.println(category);
System.out.println(e.quantity);

System.out.println("Outputs are ");

a.name();
b.id();
c.warranty();
d.seller();
e.category();
a.price();
b.available();
c.location();

}
}
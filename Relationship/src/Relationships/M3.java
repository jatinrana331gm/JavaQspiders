package Relationships;

public class M3 {

	public static void main(String[] args) {
		
		Products p1 = new Products("tv","455.6");
		Products p2=new Products("mobile","667.8");
		Products p3=new Products("laptop","667.8");
		
		Products[] p4=new Products[3]; 
		p4[0]=p1;
		p4[1]=p2;
		p4[2]=p3;
		
		Customer c=new Customer("a",p4);
		
		// System.out.println(p);
		// System.out.println(p.customer);
		System.out.println(p1.product_name);
		System.out.println(p2.product_price);
		System.out.println(p3.product_name);
	
		
	}
}

class Products{
	String product_name;
	String product_price;
	boolean available;
	Customer customer;
	
	public Products(String product_name,String product_price) {
		this.product_name=product_name;
		this.product_price=product_price;
	
	}
}
class Customer{
	String name;
	Products[] product;
	//has product
	public Customer(String name,Products[] product) {
		this.name=name;
		this.product=product;
	}
}
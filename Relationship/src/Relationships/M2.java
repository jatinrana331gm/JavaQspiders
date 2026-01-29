package Relationships;

public class M2 {
public static void main(String[] args) {
	Engine e=new Engine();
	Car c = new Car("tata","black",e);
	
	System.out.println(c);
	System.out.println(c.engine);
}
	// customer as a products
}

class Car{
	String brand;
	String color;
	Engine engine;
	
	//eager instances
	public Car(String brand,String color,Engine engine) {
		this.brand=brand;
		this.color=color;
		this.engine=engine;
		
	}
}

class Engine{
	int cc;
}
package Revsion;

public class P3 {
	String color;
	String brand;
	
	public void Write() {
		System.out.println("Writing");
	}
	public void Print() {
		System.out.println(this.color);
		System.out.println(this.brand);
	}
	
	
public static void main(String[] args) {
	P3 p = new P3();
	p.color="blue";
	p.brand="ballpen";
	
	p.Print();
}
}
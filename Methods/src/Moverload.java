
public class Moverload {

	public static void m1() {
		System.out.println("1st method");
	}
	
	public static int  m1(int a,int b) {
		System.out.println(a+b);
		return a+b;
	}
	
	public  void m1(float c,int d) {
		System.out.println(c+d);
		
	}
	

	
	public static void main(String[] args) {
	m1();
	m1(33,5);
	
	Moverload m = new Moverload();
	m.m1(34.8f,566);

	}

}

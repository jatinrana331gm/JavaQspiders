package Constructor;

public class ConsOverl {
int a ;
int b ;
String s;

ConsOverl(int a,int b, String s) {
	this.a=a;
	this.b=b;
	this.s=s;
//	System.out.println(a);
//	System.out.println(b);
//	System.out.println(s);
}

ConsOverl(){
	System.out.println("learn");
}


public static void main(String[] args) {
	ConsOverl s0 = new ConsOverl();
	ConsOverl s1= new ConsOverl(12,22,"vj");
	System.out.println(s1.a +" " + s1.b + " " +s1.s);
	ConsOverl s2= new ConsOverl(22,222,"dfe");	
}
}

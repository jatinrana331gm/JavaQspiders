package OOPS;

public class P2 {
	String name;
	
P2(){
	System.out.println("consrtuctor");
}
P2(String name){
	this.name=name;
	System.out.println(name);
}

void Show() {
	System.out.println(name);
}

public static void main(String[] args) {
	P2 p = new P2();
	P2 p1 = new P2("aman");
	p.name="raman";
	p.Show();
	
}
}

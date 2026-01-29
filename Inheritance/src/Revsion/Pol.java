package Revsion;

public class Pol {     // compile time poly 
String name;
int age;

public void printInfo(String name) {
	System.out.println(name);
}

public void printInfo(int age) {
	System.out.println(age);
}

public void printInfo(String name , int age) {
	System.out.println(name + " " + age);
}

public static void main(String[] args) {
	Pol p = new Pol();
	p.age=23;
	p.name="aman";
	
	p.printInfo(p.name);
	p.printInfo(p.age);
	p.printInfo(p.name,p.age);   // method overloading
}

}

package Collections;
import java.util.Collections;
import java.util.ArrayList;


public class MainEm {
public static void main(String[] args) {
	ArrayList<Employees> a1=new ArrayList<Employees>();
	
	Employees e1 =new Employees(1,"a",1000,"Dev");
	Employees e2 =new Employees(2,"b",2000,"Tester");
	Employees e3 =new Employees(3,"c",3000,"Manager");
	Employees e4 =new Employees(4,"d",4000,"TestLead");
	Employees e5 =new Employees(5,"e",5000,"Business Analyst");
	
	
	a1.add(e1);
	a1.add(e2);
	a1.add(e3);
	a1.add(e4);
	a1.add(e5);
	
//	System.out.println(a1);
	
//	Collections.sort(a1);
//	System.out.println(a1);
	
//	Collections.reverse(a1);
	System.out.println(a1);
	

	}
}

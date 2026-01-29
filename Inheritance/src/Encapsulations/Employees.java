package Encapsulations;

import java.io.Serializable;
public class Employees implements Serializable  {
private static Employees obj;
private String name;
private int id ;
private String Address;
private int salary;
private int bonus;

public String getname( ) {
	return name;
}
public int getid() {
	return id;
}
public String getAddress() {
	return Address;
}
public int getsalary() {
	return salary;
}
public int bonus() {
	return bonus;
}

public void setname(String name) {
	this.name =name;
}
public void setide(int id) {
	this.id =id;
}
public void setAddress(String Address) {
	this.Address =Address;
}
public void setsalary(int salary) {
	this.salary =salary;
}
public void setbonus(int bonus) {
	this.bonus =bonus;
}


// object class start
@Override
public int hashCode() {
	
	return this.id;
}

@Override
public boolean equals(Object obj) {
	
	 Employees e = (Employees) obj;
     return this.id == e.id;  
}
// end


public static void main(String[] args) {
Employees e = new Employees();

e.setname("ronak");
System.out.println("Name is : " + e.name);


e.setide(101);
System.out.println("Id is :" + e.id);

e.setAddress("rohtak");
System.out.println("Address is :" + e.getAddress());

e.setsalary(32999);
System.out.println("Salary is :"  + e.salary);

e.setbonus(299);
System.out.println("Bonus is : " + e.bonus);




// object class use
Employees e1 = new Employees();
e1.setide(101);

e1.setname("kushal");
System.out.println("Name is : " + e1.name);


e1.setide(101);
System.out.println("Id is :" + e1.id);

e1.setAddress("sonipat");
System.out.println("Address is :" + e1.getAddress());

e1.setsalary(4564);
System.out.println("Salary is :"  + e1.salary);

e1.setbonus(293);
System.out.println("Bonus is : " + e1.bonus);


Employees e2 = new Employees();
e2.setide(101);

if (e1.equals(e2)) {
    System.out.println("same");   
} else {
    System.out.println("Different employees");
}

System.out.println(e.equals(e2));



 //end


}
} 

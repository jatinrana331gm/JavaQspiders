class Employee{

public String name="Pankaj Sharma";
public int id=301;
public static String email;
public static String dept ="IT";

protected static double salary=700000;
protected  char gender='M';
protected long phoneNo=9912345678L;
protected static String address="Defence Colony";

private static String company = "Infosys";
private int experience = 5;
private static double bonus = 25000.50; 
private char gradeLevel = 'B';

static String  city = "Bangalore";
int age = 28;
static double  totalSalary = 750000.25;
boolean married = false;


public static void email(){
System.out.println(new Employee().email);
}

public void name(){
System.out.println("Your name");
System.out.println(new Employee().name);
new Employee().m1();
}

private static void company(){
System.out.println(new Employee().company);
}
private  void experience(){
System.out.println(new Employee().experience);
}

protected  static void  address(){
System.out.println(new Employee().address);
}
protected  void  phoneNo(){
System.out.println(new Employee().phoneNo);
}


static void details(){
System.out.println(new Employee().city);
System.out.println(new Employee().totalSalary);
}

 void status(){
System.out.println(new Employee().age);
System.out.println(new Employee().married);
}



public void m1() {
System.out.println(this.name);
}

public static void m2(){
int salary=1200;
System.out.println(Employee.salary);        
System.out.println(salary);
}


public static void main(String [] args){

new Employee();
new Employee();

System.out.println(new Employee());
System.out.println(new Employee().name);
System.out.println(new Employee().email);
System.out.println(new Employee().phoneNo);
System.out.println(salary);          
System.out.println(address);


Employee a=new Employee();
Employee b=new Employee();
Employee c=new Employee();
Employee d=new Employee();
Employee e=new Employee();

System.out.println(a);
System.out.println(a.gender);
System.out.println(b.email);
System.out.println(b.address);
System.out.println(c);
System.out.println(d);
System.out.println(e);

email();
a.name();
company();
d.experience();
e.address();
a.phoneNo();
b.details();
c.status();
a.m1();
m2();


}
}
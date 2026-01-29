class User{

public static String name="Ronak";
public  int id=201;
public String email="ronak@123";
public static char gender='M';

protected String  address = "Gurugram";
protected static long phoneNo=9123456784L;
protected String dob="1 Jan 2000";
protected static double height = 5.9;    

private String password = "pass123";
private int pin = 1234;
private static String secretCode = "XYZ";
private static double balance = 1000.50;

static boolean active = true; 
double totalSpent = 5000.75; 
static int age = 23;
String joinDate = "01-Jan-2020"; 

public static void name(){
System.out.println(new User().name);
}
public void email(){
System.out.println(new User().email);
}

protected static void phoneNo(){
System.out.println(new User().phoneNo);
}
protected void address(){
System.out.println(new User().address);
}

private static void balance(){
System.out.println(new User().balance);
}
private  void pin(){
System.out.println(new User().pin);
}

static void age(){
System.out.println(new User().age);
}
 void totalSpent(){
System.out.println(new User().totalSpent);
}


public static void main(String [] args){

new User();
new User();

System.out.println(new User());
System.out.println(new User().dob);
System.out.println(new User().phoneNo);

User a=new User();
User b=new User();
User c=new User();
User d=new User();
User e=new User();

System.out.println(a.name);
System.out.println(b.id);
System.out.println(c.address);
System.out.println(d.gender);
System.out.println(e);


System.out.println("Outputs are------");

a.name();
b.email();
c.phoneNo();
d.address();
e.balance();
a.pin();
b.age();
c.totalSpent();

}
}
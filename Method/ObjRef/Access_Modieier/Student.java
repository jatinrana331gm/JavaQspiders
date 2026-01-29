class Student{

String name="Diksha";
int id=101;
static String gender="female";
static char grade='A';
int age=23;
String email="diksha@1245";
long phoneNo;
static String address;
int rollNo;
int marks=85;

public static void hey(){
System.out.println("Hey Hey");
}

public void bye(){
System.out.println("Bye Bye");
}

public static void main(String[] args){

new Student();
new Student();

System.out.println(new Student());
System.out.println(new Student().name);
System.out.println(new Student().gender);
System.out.println(new Student().id);
System.out.println(new Student().grade);

Student a=new Student();
Student b=new Student();
Student c=new Student();
Student d=new Student();
Student e=new Student();


System.out.println(a.phoneNo);
System.out.println(b.address);
System.out.println(c);
System.out.println(d.rollNo);
System.out.println(address);
System.out.println(e.marks);
System.out.println(gender);

hey();
new Student().bye();
}
}
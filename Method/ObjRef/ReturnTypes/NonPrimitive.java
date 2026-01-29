class NonPrimitive {

//Using method declarations and return types and accessing them from print statements and variable decln

String name = "Ronak ";
int num = 9;

String m1(){
return "Hi";
}

static String m2(){
return "Hello";
}

String m3(String a, String b){
System.out.println(a+" "+b);
return b;
}

int m4(int a,int b){
System.out.println("Sum:"+(a+b));
return a;
}

static boolean m5(){
return true;
}

void Student(){

NonPrimitive s = new NonPrimitive();

System.out.println(s.name);
System.out.println(s.num);

return;

}

public static void main(String[]args){

NonPrimitive s = new NonPrimitive();
                                   
//Accessing methods in various ways

s.m1();
m2();
s.Student();
s.m3("apple","banana");
s.m4(22,1);

//Accessing methods inside print statement

System.out.println();
System.out.println("*accessing methods from print statement*");
System.out.println(s.m1());
System.out.println(m2());
System.out.println(s.m3("Mango","Watermelon"));
System.out.println(s.m4(2,3));

//Accessing methods inside variable declaration

int x = s.m4(0,0);
double d = s.m4(33,123);
boolean b = m5();

System.out.println();
System.out.println("*accessing methods from variable decln*");
System.out.println(x);
System.out.println(d);
System.out.println(b);

}

}
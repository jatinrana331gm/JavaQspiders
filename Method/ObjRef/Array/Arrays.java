class Arrays{
public static int[] m1() {
    int[] num = {133, 344, 227, 999, 347};
    num[1] = 34;
    System.out.println(num);
    System.out.println("Length of index is " + num.length);
    System.out.println(num[0]);
    System.out.println(num[1]);
    System.out.println(num[2]);
    System.out.println(num[3]);
    System.out.println(num[4]);
    return num;
}

public static byte[] m2()   {
byte[] num= {1,23,56,127,65};
num[0] = 34;
    System.out.println(num);
    System.out.println("Length of index is " + num.length);
    System.out.println(num[0]);
    System.out.println(num[1]);
    System.out.println(num[2]);
    System.out.println(num[3]);
    System.out.println(num[4]);
    return num;
}

public static char[] m3(){
char[] name = {'A','B','C','D','E'};
name[3] = 'F';
System.out.println(name);
    System.out.println("Length of index is " + name.length);
    System.out.println(name[0]);
    System.out.println(name[1]);
    System.out.println(name[2]);
    System.out.println(name[3]);
    System.out.println(name[4]);
    return name;
}

public static float[] m4(){
float[] values = {88.4f,22.8f,88.1f,32.1f,66.1f};
values[3] = 999.5f;
System.out.println(values);
    System.out.println("Length of index is " + values.length);
    System.out.println(values[0]);
    System.out.println(values[1]);
    System.out.println(values[2]);
    System.out.println(values[3]);
    System.out.println(values[4]);
    return values;
}

public static double[] m5(){
double[] values = {889.4,225.8,788.1,332.1,466.1};
values[2] = 999.5;
System.out.println(values);
    System.out.println("Length of index is " + values.length);
    System.out.println(values[0]);
    System.out.println(values[1]);
    System.out.println(values[2]);
    System.out.println(values[3]);
    System.out.println(values[4]);
    return values;
}

public static long[] m6(){
long[] values = {88454,67878,566767,34345544,343544};
values[2] = 233434;
System.out.println(values);
    System.out.println("Length of index is " + values.length);
    System.out.println(values[0]);
    System.out.println(values[1]);
    System.out.println(values[2]);
    System.out.println(values[3]);
    System.out.println(values[4]);
    return values;
}


public static boolean[] m7(){
boolean[] values = {true,false,true,true,false};
values[2] = false;
System.out.println(values);
    System.out.println("Length of index is " + values.length);
    System.out.println(values[0]);
    System.out.println(values[1]);
    System.out.println(values[2]);
    System.out.println(values[3]);
    System.out.println(values[4]);
    return values;
}

public static short[] m8() {
    short[] num = {233, 344, 227, 309, 290};
    
    System.out.println(num);
    System.out.println("Length of index is " + num.length);
    System.out.println(num[0]);
    System.out.println(num[1]);
    System.out.println(num[2]);
    System.out.println(num[3]);
    System.out.println(num[4]);

    num[4] = 234;
     num[2] = 12;
    System.out.println("new num 4 " + " " + num[4]);
    return num;
}

public static String[] m9(){
String[] names = {"ronak","mohit","4545","true","@","sahil","aman"};
names[1] = "sonu";
System.out.println(names);
 System.out.println("Length of index is " + names.length);
    System.out.println(names[0]);
    System.out.println(names[1]);
    System.out.println(names[2]);
    System.out.println(names[3]);
    System.out.println(names[4]);
    return names;
}

public static void main(String[]args){
Arrays s = new Arrays();
s.m1();
s.m2();
s.m3();
s.m4();
s.m5();
s.m6();
s.m7();
s.m8();
s.m9();
}
}
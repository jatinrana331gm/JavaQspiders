class RecursionCall{

public static void m1(){

m3();

}

public static void m2(){

m3();
}

public static void m3(){

m1();
}

public static void main(String[]args)   {

m2();

}
}
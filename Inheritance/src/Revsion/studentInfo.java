package Revsion;

class studentInfo{
String name;
int age;
	
	
    studentInfo() {
        System.out.println("hello");      // no argument
    }
    
    studentInfo(String name,int age){     //Parameterized 
    	this.name= name;
    	this.age=age;
    }
    
    public void printInfo() {
    	System.out.println(this.name);
    	System.out.println(this.age);
    }
    public static void main(String[] args) {
        studentInfo s= new studentInfo();
//        System.out.println(s);
        
        s.name="aman";
        s.age=24;
        s.printInfo();
        
        // or
        studentInfo s1= new studentInfo("rahul",29);
      s1.printInfo();
        
        
    }
}

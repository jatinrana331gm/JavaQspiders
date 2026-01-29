class Employee {
    int a = 10;
    int b = 20;
    static int c = 30;
    String s = "Employee";

    public static void Employee() {
        System.out.println("Employee");
    }

    public void m1() {
        System.out.println("Hello");
    }

    public void m2() {
        System.out.println("Hii");
    }

    public static void main(String[] args) {
      
        new Employee().m2();
  
      Employee s1 = new Employee();
        Employee s2 = new Employee();

        
        System.out.println(s1.a);
        System.out.println(s1.b);

       
        System.out.println(new Employee());
        System.out.println(new Employee());

       
        Employee id = new Employee();
        Employee name = new Employee();
        Employee depart = new Employee();
        Employee email = new Employee();
        Employee salary = new Employee();

        System.out.println(id);
        System.out.println(name);
        System.out.println(depart);
        System.out.println(email);
        System.out.println(salary);

    
        s1.m1();
        s2.m2();
Employee();
    }
}

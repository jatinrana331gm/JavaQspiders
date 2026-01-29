class Student {
    int a = 10;
    int b = 20;
    static int c = 30;
    String s = "Student";

    public static void Student() {
        System.out.println("Hy");
    }

    public void m1() {
        System.out.println("Hello");
    }```

    public void m2() {
        System.out.println("Hii");
    }

    public static void main(String[] args) {
        new Student().m2();
        System.out.println(new Student().a); 
        System.out.println(new Student().b);

        Student s1 = new Student();
        Student s2 = new Student();

        System.out.println(s1.a);
        System.out.println(s1.b);
        System.out.println(new Student());
        System.out.println(new Student());

        Student name = new Student();
        Student age = new Student();
        Student email = new Student();
        Student address = new Student();
        Student grade = new Student();

        System.out.println("Reference variables printing:");
        System.out.println(name);
        System.out.println(age);
        System.out.println(email);
        System.out.println(address);
        System.out.println(grade);

        System.out.println("Static variable: " + c);
        s1.m1();
        s2.m2();
      
    }
}

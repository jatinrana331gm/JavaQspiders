class Student {

    public static void student() {
        Student s1 = new Student();
        Student s2 = new Student();
        Student s3 = new Student();
        Student s4 = new Student();
        Student s5 = new Student();
        Student s6 = new Student();

        Student[] x = {s1, s2, s3, s4, s5};
        

        System.out.println("Array reference: " + x);
        System.out.println("s1 is " + " " +s1);
        System.out.println("s2 is " + " " +s2);
        System.out.println("s3 is " + " " +s3);
        System.out.println("s4 is " + " " +s4);
        System.out.println("s5 is " + " " +s5);
        System.out.println("s6 is " + " " +s6);

        System.out.println("Number of students: " + x.length);
         x[1] = s6;
        System.out.println(x[1]);

    }

    public static void main(String[] args) {                                                                                                                                                                                                                                       
        student();
    }
}

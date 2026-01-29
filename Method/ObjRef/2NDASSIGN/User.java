class User {
    public void m1() {
        System.out.println("Hello");
    }

    public void m2() {
        System.out.println("Hi");
    }

    public static void main(String[] args) {
        new User();
        new User();

        System.out.println(new User());
        System.out.println(new User());
        System.out.println(new User());

        User name = new User();
        User email = new User();
        User address = new User();
        User phoneNo = new User();
        User id = new User();

        System.out.println(name);
        System.out.println(email);
        System.out.println(address);
        System.out.println(phoneNo);
        System.out.println(id);

        User s1 = new User();
        User s2 = new User();

        s1.m1();
        s2.m2();
    }
}

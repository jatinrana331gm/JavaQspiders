class Customer {
    public void m1() {
        System.out.println("Hello");
    }

    public void m2() {
        System.out.println("Hi");
    }

    public static void main(String[] args) {
        new Customer();
        new Customer();

        System.out.println(new Customer());
        System.out.println(new Customer());
        System.out.println(new Customer());

        Customer name = new Customer();
        Customer email = new Customer();
        Customer id = new Customer();
        Customer address = new Customer();
        Customer gender = new Customer();

        System.out.println(name);
        System.out.println(email);
        System.out.println(id);
        System.out.println(address);
        System.out.println(gender);

        Customer s1 = new Customer();
        Customer s2 = new Customer();

        s1.m1();
        s2.m2();
    }
}

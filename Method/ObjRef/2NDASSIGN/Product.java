class Product {
    public void m1() {
        System.out.println("Hello");
    }

    public void m2() {
        System.out.println("Hi");
    }

    public static void main(String[] args) {
        new Product();
        new Product();

        System.out.println(new Product());
        System.out.println(new Product());
        System.out.println(new Product());

        Product id = new Product();
        Product price = new Product();
        Product quality = new Product();
        Product brand = new Product();
        Product category = new Product();

        System.out.println(id);
        System.out.println(price);
        System.out.println(quality);
        System.out.println(brand);
        System.out.println(category);

        Product s1 = new Product();
        Product s2 = new Product();

        s1.m1();
        s2.m2();
    }
}

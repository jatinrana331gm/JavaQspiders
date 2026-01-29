package Constructor.simple;

public class Con2 {

    private int d;
    private float e;
    private String r;

    Con2() {
        System.out.println("hello");
    }

    Con2(int a, int b) {
        System.out.println(a + b);
    }

    Con2(float a, int b) {
        System.out.println(a + b);
    }

    Con2(int d, float e) {
        this.d = d;
        this.e = e;

        System.out.println("d = " + this.d + ", e = " + this.e);
    }

    public static void main(String[] args) {

        Con2 s1 = new Con2();
        Con2 s2 = new Con2(334, 454);
        Con2 s3 = new Con2(334.4f, 454);
        Con2 s4 = new Con2(334, 454.455f);
    }
}

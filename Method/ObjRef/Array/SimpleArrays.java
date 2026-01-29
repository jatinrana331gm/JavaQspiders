class SimpleArrays {

    static int[] m1() {
        int[] a = {10, 20, 30};
        System.out.println(a[0]);
        return a;
    }

    static String[] m2() {
        String[] s = {"A", "B", "C"};
        System.out.println(s[1]);
       return s;
    }

    static void m3() {
        double[] d = {1.1, 2.2, 3.3};
        System.out.println(d[2]);
    }

    static void m4() {
        boolean[] b = {true, false};
        System.out.println(b[0]);
    }

    static void m5() {
        char[] c = {'X', 'Y', 'Z'};
        System.out.println(c[1]);
    }

    static void m6() {
        float[] f = {1.5f, 2.5f, 3.5f};
        System.out.println(f[2]);
    }

    static void m7() {
        long[] l = {100L, 200L, 300L};
        System.out.println(l[1]);
    }

    static void m8() {
        short[] s = {5, 10, 15};
        System.out.println(s[2]);
    }

    static void m9() {
        byte[] b = {1, 2, 3};
        System.out.println(b[0]);
    }

    static void m10() {
        String[] names = {"Ravi", "Neha", "Karan"};
        System.out.println(names[2]);
    }

    void m11() {
        int[] a = {5, 6, 7};
        System.out.println(a[1]);
    }

    void m12() {
        String[] s = {"Apple", "Banana"};
        System.out.println(s[0]);
    }

    void m13() {
        char[] c = {'A', 'B'};
        System.out.println(c[1]);
    }

    void m14() {
        boolean[] b = {false, true};
        System.out.println(b[1]);
    }

    void m15() {
        double[] d = {10.5, 20.5};
        System.out.println(d[0]);
    }

    void m16() {
        float[] f = {9.9f, 8.8f};
        System.out.println(f[1]);
    }

    void m17() {
        long[] l = {5000L, 9000L};
        System.out.println(l[0]);
    }

    void m18() {
        short[] s = {4, 8, 12};
        System.out.println(s[1]);
    }

    void m19() {
        byte[] b = {9, 8, 7};
        System.out.println(b[2]);
    }

    void m20() {
        String[] color = {"Red", "Green", "Blue"};
        System.out.println(color[0]);
    }

    public static void main(String[] args) {

        SimpleArrays obj = new SimpleArrays();

        m1();
        SimpleArrays.m2();
        obj.m3();
        new SimpleArrays().m4();
        SimpleArrays.m5();
        m6();
        SimpleArrays.m7();
        new SimpleArrays().m8();
        obj.m9();
        m10();

        obj.m11();
        new SimpleArrays().m12();
        SimpleArrays ref = new SimpleArrays();
        ref.m13();
        new SimpleArrays().m14();
        obj.m15();
        ref.m16();
        new SimpleArrays().m17();
        obj.m18();
        ref.m19();
        new SimpleArrays().m20();
    }
}

class Power {
    public static void main(String[] args) {
        square();
        cube();
    }
    
    public static void square() {
        int sqr = 5;
        int num = sqr * sqr;
        System.out.println(num);
    }

    public static void cube() {
        int n = 3;
        int res = n * n * n;
        System.out.println(res);
    }
}

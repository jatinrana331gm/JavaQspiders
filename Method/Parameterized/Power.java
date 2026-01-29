class Power {
    public static void main(String[] args) {
        square(3);
        cube(6);
    }
    
    public static void square(int sqr) {
       
        int num = sqr * sqr;
        System.out.println(num);
    }

    public static void cube(int n) {
        
        int res = n * n * n;
        System.out.println(res);
    }
}

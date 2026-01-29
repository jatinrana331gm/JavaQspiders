class Great {
    public static void main(String[] args) {
     int a = 25;
    int  b = 42;
     int  c = 17;
        int greatest = (a > b) ? (a > c ? a : c) : (b > c ? b : c);

        System.out.println("The greatest number is: " + greatest);
    }
}

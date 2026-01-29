class  Square{
    public static void main(String[] args) {
        area();
        perimeter();
    }
    
    public static void area() {
        int side = 5;
        int sqr = side*side;
        System.out.println(sqr);
    }

    public static void perimeter() {
        int side = 3;
        int perimeter = 4 * side;
        System.out.println(perimeter);
    }
}

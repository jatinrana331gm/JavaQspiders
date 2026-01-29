class  Square{
    public static void main(String[] args) {
        area(23);
        perimeter(7);
    }
    
    public static void area(int side ) {
         
       int sqr = side*side;
        System.out.println(sqr);
    }

    public static void perimeter(int side) {
        
        int perimeter = 4 * side;
        System.out.println(perimeter);
    }
}

class  Rectangle{
    public static void main(String[] args) {
        area();
        perimeter();
    }
    
    public static void area() {
        int length = 5;
        int breadth = 12;
        int area = length*breadth;
        System.out.println(area);
    }

    public static void perimeter() {
        int length = 5;
        int breadth = 12;
        int perimeter = 2 * (length + breadth);
        System.out.println(perimeter);
    }
}

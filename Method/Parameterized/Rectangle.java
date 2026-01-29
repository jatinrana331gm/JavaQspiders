class  Rectangle{
    public static void main(String[] args) {
        area(22,34);
        perimeter(26,45);
    }
    
    public static void area( int length,int breadth ) {+
     
       int area = length*breadth;
        System.out.println(area);
    }

    public static void perimeter(int length,int breadth) {
      
        int perimeter = 2 * (length + breadth);
        System.out.println(perimeter);
    }
}

class TypeCastingAssignment {
    public static void main(String[] args) {
        byte b = 100;   

        
        short s = b;       
        int i = b;         
        long l = b;        
        float f = b;       
        double d = b;     
        char c = (char) b; 
     
        System.out.println("Byte value: " + b);
        System.out.println("Byte to Short: " + s);
        System.out.println("Byte to Int: " + i);
        System.out.println("Byte to Long: " + l);
        System.out.println("Byte to Float: " + f);
        System.out.println("Byte to Double: " + d);
        System.out.println("Byte to Char: " + c);
    }
}

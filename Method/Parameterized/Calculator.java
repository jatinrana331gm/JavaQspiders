class  Calculator{
    public static void main(String[] args) {
        add(22,25);
        subtract(25,22);
        multiply(20,35);
        division(10,2);
    }
    
    public static void add(int n1 , int n2 ) {
          int add = n1 + n2;
        System.out.println(add);
    }

    public static void subtract(int n1 , int n2) {
        
        int subtract = n1-n2;
        System.out.println(subtract);
    }


    public static void multiply(int n1 , int n2) {
        int multiply = n1*n2;
        System.out.println(multiply);
    }


    public static void division(int n1 , int n2) {
        
        int division = n1 / n2;
        System.out.println(division);
    }

}

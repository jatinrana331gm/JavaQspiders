class  Calculator{
    public static void main(String[] args) {
        add();
        subtract();
        multiply();
        division();
    }
    
    public static void add() {
        int n1 = 5;
        int n2 = 12;
        int add = n1 + n2;
        System.out.println(add);
    }

    public static void subtract() {
        int n1 = 15;
        int n2 = 12;
        int subtract = n1-n2;
        System.out.println(subtract);
    }


    public static void multiply() {
        int n1 = 15;
        int n2 = 12;
        int multiply = n1*n2;
        System.out.println(multiply);
    }


    public static void division() {
        int n1 = 15;
        int n2 = 12;
        int division = n1 / n2;
        System.out.println(division);
    }

}

package FabSeries;

public class Fibn {
    public static void main(String[] args) {

        int a = 0;
        int b = 1;

        while (true) {
            int c = a + b;
            a = b;
            b = c;

            if (c > 200) {  
                break;
            }

            if (c >= 100 && c <= 200) {   
                System.out.println(c);
            }
        }
    }
}

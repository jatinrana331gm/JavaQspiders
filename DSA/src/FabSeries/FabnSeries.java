package FabSeries;

public class FabnSeries {
    public static void main(String[] args) {

        int a = 0;
        int b = 1;

        for (;;) {     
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


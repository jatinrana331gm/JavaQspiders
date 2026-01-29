package Pattern;

public class P13 {
    public static void main(String[] args) {
        for (int i = 1; i <= 5; i++) {

            if (i == 1 || i == 5) {
              
                System.out.println("1       5");
            } 
            else if (i == 2 || i == 4) {
             
                System.out.println("1 2   4 5");
            } 
            else if (i == 3) {
              
                System.out.println("1 2 3 4 5");
            }
            
        }
    }
}

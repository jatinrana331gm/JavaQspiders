
import java.util.Scanner;

class Switch1 {

    public static void main(String[] args) {

        System.out.print("Enter number : ");
        Scanner s = new Scanner(System.in);
        int num = s.nextInt();

        switch (num) {
            case 1:
                System.out.println("ha yahi ha case 1");
                break;
            case 2:
                System.out.println("case 2 hoga ");
                break;
            case 3:
                System.out.println("case 3 hoga");
                break;
            default:
                System.out.println("default hoga fir");
                break;

        }
    }
}

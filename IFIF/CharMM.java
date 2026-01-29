import java.util.Scanner;

class CharMm {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter a character:");
        char ch = s.next().charAt(0);

        if ( ch == 'm' || ch =='M') {
            System.out.println("character is m/M");
        }
if ( ch != 'm' && ch !='M') {
            System.out.println("character not is m/M");
        }

    }
}

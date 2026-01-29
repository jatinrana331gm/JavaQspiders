import java.util.Scanner;

class CharD {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter a Character:");
        char ch = s.next().charAt(0);

        if ( ch == 'D') {
            System.out.println("character is D");
        }
if ( ch != 'D') {
            System.out.println("character is NOT  D");
        }

    }
}

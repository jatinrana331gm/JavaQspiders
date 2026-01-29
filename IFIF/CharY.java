import java.util.Scanner;

class CharY {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter a character:");
        char ch = s.next().charAt(0);

        if ( ch == 'y') {
            System.out.println("character is y");
        }
if ( ch != 'y') {
            System.out.println("character is not y");
        }

    }
}

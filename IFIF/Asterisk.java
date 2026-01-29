import java.util.Scanner;

class Asterisk {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter a character: ");
        char ch = s.next().charAt(0);

        if (ch == '*') {
            System.out.println("The character is an asterisk (*).");
        }


        if (ch != '*') {
            System.out.println("The character is not an asterisk (*).");
        }

        
    }
}

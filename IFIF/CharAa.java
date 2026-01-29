import java.util.Scanner;

class CharAa {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter a character:");
        char ch = s.next().charAt(0);

        if ( ch =='z') {
            System.out.println("character is 'z'");
        }
if ( ch !='z') {
            System.out.println("character is not 'z'");
        }

    }
}

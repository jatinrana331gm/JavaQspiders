import java.util.Scanner;

class Chari {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter a Character:");
        char ch = s.next().charAt(0);

        if ( ch == 'i') {
            System.out.println("character is i");
        }


        if ( ch != 'i') {
            System.out.println("character is not i");
        }

    }
}

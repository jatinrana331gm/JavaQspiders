import java.util.Scanner;

class CharA {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter a character:");
        char ch = s.next().charAt(0);

        if ( ch =='A') {
            System.out.println("character is 'A'");
        }
          if ( ch !='A') {
            System.out.println("character is not 'A'");
        }
    }
}

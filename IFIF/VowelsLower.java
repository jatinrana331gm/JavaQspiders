import java.util.Scanner;

class VowelsLower {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter a character:");
        char ch = s.next().charAt(0);

        if (ch >= 'a' && ch <= 'z' && (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u')) {
            System.out.println("Character is a lowercase vowel");
        }
    }
}

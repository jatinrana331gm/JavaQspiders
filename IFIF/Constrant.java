import java.util.Scanner;

class Constrant {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter a character: ");
        char ch = s.next().charAt(0);

        ch = Character.toLowerCase(ch);
        if (ch >= 'a' && ch <= 'z' && ch != 'a' && ch != 'e' && ch != 'i' && ch != 'o' && ch != 'u') {
            System.out.println(ch + " is a consonant.");
        }
    }
}

import java.util.Scanner;

class Special{
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter a character: ");
        char ch = s.next().charAt(0);

                if (!Character.isLetter(ch) && !Character.isDigit(ch)) {
            System.out.println(ch + " is a special character.");
        }

        s.close();
    }
}

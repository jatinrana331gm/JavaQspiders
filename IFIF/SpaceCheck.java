import java.util.Scanner;

class SpaceCheck {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter a character: ");
        char ch = s.next().charAt(0);
s.nextLine();
      if (ch == ' ')
    System.out.println("You entered a space: '" + ch + "'");
       
    }
}

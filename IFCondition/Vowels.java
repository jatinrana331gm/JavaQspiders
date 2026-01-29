import java.util.Scanner;

class Vowels {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter a number:");
        char ch = s.next().charAt(0);

        if ( ch == 'a' || ch=='e' || ch=='i' || ch=='o' || ch== 'u'){
            System.out.println("character is a Vowel");
        }
    }
}

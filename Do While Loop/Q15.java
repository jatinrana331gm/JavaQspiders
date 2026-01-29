// Q15. A,C,E,G,......

class Q15 {
    public static void main(String[] args) {
        char ch = 'A';
        do {
            System.out.print(ch + " ");
            ch += 2;
        } while (ch <= 'Z');
    }
}

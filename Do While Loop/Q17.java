// Q17. A,D,G,J,.....

class Q17 {
    public static void main(String[] args) {
        char ch = 'A';
        do {
            System.out.print(ch + " ");
            ch += 3;
        } while (ch <= 'Z');
    }
}

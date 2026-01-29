class Pattern5 {
    public static void main(String[] args) {
int num=11;
        for (int i = 1; i <= 5; i++) {

            for (int j = 1; j <= 5; j++) {
                System.out.print( num + " ");
num++;
            }

            System.out.println(); 
num+=5;
        }
    }
}
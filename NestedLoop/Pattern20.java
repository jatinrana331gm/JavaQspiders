

class Pattern20 {
    public static void main(String[] args) {
        int num = 1;
        for(int i = 1; i <= 5; i++) {
            for(int j = 1; j <= 5; j++) {
                if(i == 1 || i == 5 || j == 1 || j == 5)
                    System.out.print(num++ + " ");
                else if((i == 2 || i == 3 || i == 4) && (j == 1 || j == 5))
                    System.out.print(num++ + " ");
                else
                    System.out.print("  ");
            }
            System.out.println();
        }
    }
}

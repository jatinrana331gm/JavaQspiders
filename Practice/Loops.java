class Loops {
    public static void main(String[] args) {
        
        // while loop for numbers
        int a = 0;
        while (a <= 10) {
            System.out.println(a);
            a++;
        }

        // print name 5 times
        String name = "jatin";
        int count = 0;

        while (count < 5) {
            System.out.println(name);
            count++;
        }



        //do while
      int num1 = 1;
        do {
            System.out.println("do-while: " + num1);
            num1++;
        } while (num1 <= 5);


// for loop
String fir = "ronak";
    for (int i = 0; i <= 10; i++) {
        if (i %2 ==0  || i %3 == 1)
    System.out.println(i + " " + fir);
}

    }
}

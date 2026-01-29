package com.tcs.assignmentss.max;

class Sum {

    public static int sum(int a, int b) {
        return a + b;
    }

    public static int sum(int a, int b, int c) {
        return a + b + c;
    }

    public static double sum(double a, double b) {
        return a + b;
    }

    public static void main(String[] args) {
        System.out.println(sum(5, 3));
        System.out.println(sum(2, 4, 6));
        System.out.println(sum(5.5, 2.3));
    }
}


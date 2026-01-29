package com.tcs.assignmentss.max;

public class volume {

    public static void volume(int side) {
        int result = side * side * side;
        System.out.println("Volume of Cube = " + result);
    }

    public static void volume(int r, int h) {
        double result = 3.14 * r * r * h;
        System.out.println("Volume of Cylinder = " + result);
    }

    public static void main(String[] args) {
        
        volume(5);     
        volume(3, 10);  
        
    }
}

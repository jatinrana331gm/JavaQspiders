package Collections;

import java.util.ArrayList;

public class MyArrayList {
    public static void main(String[] args) {
        ArrayList a1 = new ArrayList();
        
        a1.add(10);
        a1.add(20);
        a1.add(30);

        System.out.println(a1);

        
        //contains  methods
        System.out.println(a1.contains(20));
   
        // isEmpty methods
        System.out.println(a1.isEmpty());
        
        // int size() methods
System.out.println(a1.size());
    
//
System.out.println(a1.containsAll(a1));

System.out.println(a1.addAll(a1));

//
ArrayList a2 = new ArrayList();
a2.add(30);
a2.add(40);
a2.add(50);
a2.addAll(2,a1);

System.out.println(a2);

System.out.println(a2.containsAll(a1));

//get method
System.out.println(a2.get(3));

//set method

a2.set(1, 20);
System.out.println(a2);

//with add
a2.add(1,12);
System.out.println(a2);

// index of
System.out.println(a2.indexOf(3));

// remove method
a2.remove(2);
System.out.println(a2);
    }
}

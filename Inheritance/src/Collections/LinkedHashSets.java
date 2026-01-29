package Collections;

import java.util.LinkedHashSet;
import java.util.Iterator;

public class LinkedHashSets {
    public static void main(String[] args) {

        LinkedHashSet<Integer> set = new LinkedHashSet<>();

        set.add(10);
        set.add(20);
        set.add(30);
        set.add(40);
        set.add(50);
        set.add(45);                                             //    maintain insertion orders 

        System.out.println(set );

        //                                                               with while loop
        Iterator<Integer> i = set.iterator();
        while (i.hasNext()) {
            System.out.println(i.next());
        }

        //                                                             with for-each / advanced loop
        for (int j : set) {
            System.out.print(j + " ");
        }
    }
}

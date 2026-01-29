package Collections;

import java.util.HashSet;
import java.util.Iterator;

public class Sets {
    public static void main(String[] args) {

        HashSet<Integer> set = new HashSet<>();

        set.add(10);
        set.add(20);
        set.add(30);
        set.add(40);
        set.add(50);                        // not maintain insertion order

        System.out.println(set);
        
//                                                          with while loop 
        Iterator<Integer> i = set.iterator();
        while (i.hasNext()) {
            System.out.println(i.next());
        }
        
  //                                                          with for each/advanced loop 
        for(int j: set) {
        	System.out.print(j + " ");
        } 
    }
}

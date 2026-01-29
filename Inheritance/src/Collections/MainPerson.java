package Collections;

import java.util.ArrayList;
import java.util.Collections;

public class MainPerson {
    public static void main(String[] args) {

        ArrayList<Person> a1 = new ArrayList<>();

        Person e1 = new Person(1, "a", 1000L, "Dev");
        Person e2 = new Person(2, "b", 2000L, "Tester");
        Person e3 = new Person(3, "c", 3000L, "Manager");
        Person e4 = new Person(4, "d", 4000L, "TestLead");
        Person e5 = new Person(5, "e", 5000L, "Business Analyst");

        a1.add(e1);
        a1.add(e2);
        a1.add(e3);
        a1.add(e4);
        a1.add(e5);

        // sorting
//        Collections.sort(a1);

        System.out.println(a1);
    }
}

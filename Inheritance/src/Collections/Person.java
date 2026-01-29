package Collections;

public class Person implements Comparable<Person> {

    int id;
    String name;
    Long phoneNo;
    String designation;

    // constructor
    public Person(int id, String name, Long phoneNo, String designation) {
        this.id = id;
        this.name = name;
        this.phoneNo = phoneNo;
        this.designation = designation;
    }

    @Override
    public String toString() {
        return "Person [id=" + id +
               ", name=" + name +
               ", phoneNo=" + phoneNo +
               ", designation=" + designation + "]";
    }

    // sort by designation
    @Override
    public int compareTo(Person p) {
        return this.designation.compareTo(p.designation);
    }
}

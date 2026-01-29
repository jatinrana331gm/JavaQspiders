package Collections;

public class Employees  implements Comparable<Employees>{
    int id;
    String name;
    Double salary;
    String designation;

    // constructor
    public Employees(int id, String name, double salary, String designation) {
        this.id = id;
        this.name = name;
        this.salary = salary;
        this.designation = designation;       
    }

    // override toString()
    @Override
    public String toString() {
        return "Employees [id=" + id +
               ", name=" + name +
               ", salary=" + salary +
               ", designation=" + designation + "]";
    }
    
    @Override 
    public int compareTo(Employees e) {
//    	return this.id =e.id;
    	
//    	if (this.salary<e.salary) {   //or
//    		return - 1;
//    	}else {
//    		return 1;
//    	}
    	
//    	return this.salary.compareTo(e.salary);    // or
    	
//    	return this.name.compareTo(e.name);
//    	return this.designation.compareTo(e.designation);
//    	return this.id.compareTo(e.id);
    	
    	}
}

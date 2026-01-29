package Encapsulationss;

public class EmployeeBaseClass {
	private int salary;
	private String email;

	public EmployeeBaseClass(int salary, String email) {
		this.salary = salary;
		this.email = email;
	}

	public long getnumber() {
		return salary;
	}

	public String getemail() {
		return email;
	}

	public void setnumber(int salary) {
		this.salary = salary;
	}

	public void setemail(String email) {
		this.email = email;
	}
}

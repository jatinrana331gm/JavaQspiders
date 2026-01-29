package Encapsulationss;

public class Encapsulation1 {

	private int id;
	private String name;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public static void main(String[] args) {

		Encapsulation1 e = new Encapsulation1();

		e.setId(101);
		e.setName("Jatin");

		System.out.println(e.getId());
		System.out.println(e.getName());
	}
}

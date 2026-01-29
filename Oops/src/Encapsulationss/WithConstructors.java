package Encapsulationss;

public class WithConstructors {

	private int id;
	private String name;

	public WithConstructors(int id, String name) {
		this.id = id;
		this.name = name;
	}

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

		WithConstructors e = new WithConstructors(101, "Jatin");

		System.out.println(e.getId());
		System.out.println(e.getName());

		e.setId(202);
		e.setName("Rahul");

		System.out.println(e.getId());
		System.out.println(e.getName());
	}
}

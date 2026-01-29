package Encapsulationss;

public class CompanyBaseClass {
	private String name;
	private String location;
	private String products;

	public CompanyBaseClass(String name, String location, String products) {
		this.name = name;
		this.location = location;
		this.products = products;
	}

	public String getname() {
		return name;
	}

	public String getlocation() {
		return location;
	}

	public String getproducts() {
		return products;
	}

	public void setname(String name) {
		this.name = name;
	}

	public void setlocation(String location) {
		this.location = location;
	}

	public void setproducts(String products) {
		this.products = products;
	}
}

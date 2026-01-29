package Encapsulationss;

public class CompanySuperClass {
	public static void main(String[] args) {
		CompanyBaseClass c = new CompanyBaseClass("Techbridge", "Gurugram", "It Services");
		System.out.println(
				"Company name: " + c.getname() + " | Location: " + c.getlocation() + " | Products: " + c.getproducts());
	}
}

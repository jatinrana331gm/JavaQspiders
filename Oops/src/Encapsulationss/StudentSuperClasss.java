package Encapsulationss;

public class StudentSuperClasss {
	public static void main(String[] args) {
		StudentBaseClass s = new StudentBaseClass(101, "Jatin");
		StudentBaseClass s2 = new StudentBaseClass(102, "Aman");
		StudentBaseClass s3 = new StudentBaseClass(103, "Ronak");

		System.out.println(s.getId());
		System.out.println(s.getName());
		System.out.println("=========================");

		System.out.println(s2.getId());
		System.out.println(s2.getName());
		System.out.println("=========================");

		System.out.println(s3.getId());
		System.out.println(s3.getName());
		System.out.println("=========================");

		s.setId(104);
		s.setName("roni");

		System.out.println(s.getId());
		System.out.println(s.getName());
	}
}

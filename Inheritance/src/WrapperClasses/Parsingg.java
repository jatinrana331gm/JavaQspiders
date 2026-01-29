package WrapperClasses;

public class Parsingg {
public static void main(String[] args) {
	String s ="123a";
	Integer i =Integer.parseInt(s);
	System.out.println(i.TYPE);
	
	Double d =Double.parseDouble(s);
	System.out.println(d);
	System.out.println(d.TYPE);
}
}

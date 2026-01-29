package EncapsulationsCustom;

public class B {
public static void main(String[] args) {
	String  name="rahul";
	if(name == "rahul") {
		System.out.println("valid name");
	}else {
		throw new InvalidnameException();
	}
}
}



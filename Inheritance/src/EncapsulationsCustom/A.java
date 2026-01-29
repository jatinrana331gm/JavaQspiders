package EncapsulationsCustom;

public class A {
public static void main(String[] args) {
	int Password =223;
	if(Password ==123) {
	System.out.println("valid password");
} else {
	throw new InvalidPasswordException();
}
}

}

// class extends RuntimeException or Exception
// RuntimeException Unchecked exception
// Exception Checked exception

class InvalidPasswordException extends RuntimeException{
	// getMessage() // overide
	@Override
	public String getMessage() {
		return "invalid password";
	}
 }


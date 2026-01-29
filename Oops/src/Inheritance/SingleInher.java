package Inheritance;

class SingleInher {
	
	 SingleInher(){
		System.out.println("constructor here");
	}

	public void show() {
		System.out.println("ok");
	}
}

class B extends SingleInher {

B(){
	System.out.println("constructor here 2");
}
	@Override
	public void show() {
		System.out.println("okkk");
	}

	public static void main(String[] args) {

		SingleInher s = new SingleInher();
		SingleInher s1 = new B();
		s1.show();
		s.show();
	}
}

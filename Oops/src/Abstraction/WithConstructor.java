package Abstraction;

abstract class Transport {
	Transport() {
		System.out.println("Transport constructor called");
	}

	abstract void start();
}

class Bus extends Transport {
	Bus() {
		System.out.println("Bus constructor called");
	}

	@Override
	void start() {
		System.out.println("Bus started");
	}
}

public class WithConstructor {
	public static void main(String[] args) {
		Bus myBus = new Bus();
		myBus.start();
	}
}

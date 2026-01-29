package Abstraction;

abstract class Vehicle {

	abstract void start();

	void stop() {
		System.out.println("Vehicle stopped.");
	}
}

class Car extends Vehicle {
	@Override
	void start() {
		System.out.println("Car started with key.");
	}
}

public class Abstraction1 {
	public static void main(String[] args) {
		Car myCar = new Car();
		myCar.start();
		myCar.stop();
	}
}

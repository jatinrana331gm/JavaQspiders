package Abstraction;

public interface Abstractions {
void start();
}

class Suv implements Abstractions{
	@Override
	public void start() {
		System.out.println("car started");
	}
}

package Abstraction;

abstract class Machine {
	String model;

	Machine(String model) {
		this.model = model;
		System.out.println("Machine constructor called for: " + model);
	}

	abstract void start();

	void stop() {
		System.out.println(model + " stopped successfully.");
	}

	void powerSource() {
		System.out.println(model + " uses electricity/fuel/solar power.");
	}
}

class Robot extends Machine {
	int batteryLife;

	Robot(String model, int batteryLife) {
		super(model);
		this.batteryLife = batteryLife;
		System.out.println("Robot constructor called with battery life: " + batteryLife + " hours");
	}

	@Override
	void start() {
		System.out.println(model + " robot started functioning.");
	}

	void displayBattery() {
		System.out.println(model + " has battery life of " + batteryLife + " hours.");
	}
}

class Drone extends Machine {
	int flightRange;

	Drone(String model, int flightRange) {
		super(model);
		this.flightRange = flightRange;
		System.out.println("Drone constructor called with flight range: " + flightRange + " km");
	}

	@Override
	void start() {
		System.out.println(model + " drone started flying.");
	}

	void displayRange() {
		System.out.println(model + " can fly up to " + flightRange + " km.");
	}
}

public class AllAbstractions {
	public static void main(String[] args) {
		System.out.println("=== ROBOT INFO ===");
		Robot robo1 = new Robot("RoboMax", 12);
		robo1.start();
		robo1.stop();
		robo1.powerSource();
		robo1.displayBattery();

		System.out.println("\n=== DRONE INFO ===");
		Drone drone1 = new Drone("SkyFly", 50);
		drone1.start();
		drone1.stop();
		drone1.powerSource();
		drone1.displayRange();
	}
}

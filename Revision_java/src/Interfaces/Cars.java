package Interfaces;

//Define an interface
interface Vehicle {
 void start();  // method without body
 void stop();
}

//Implement the interface in a class
class Car implements Vehicle {
 @Override
 public void start() {
     System.out.println("Car is starting");
 }

 @Override
 public void stop() {
     System.out.println("Car is stopping");
 }
}

public class Cars {
 public static void main(String[] args) {
     Vehicle myCar = new Car();
     myCar.start();
     myCar.stop();
 }
}


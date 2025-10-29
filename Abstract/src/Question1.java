

abstract class Vehicle {

	void showColor() {
		System.out.println("Vehicle color is Black");
	}

	public abstract int getWheels();

	abstract double getPrice();
}

class Bike extends Vehicle {

	@Override
	public int getWheels() {
		return 2;
	}

	@Override
	double getPrice() {

		return 45000;
	}
}

public class Question1 {

	public static void main(String[] args) {

		Bike bike = new Bike();
		bike.showColor();
		System.out.println("Bike has " + bike.getWheels() + " wheels.");
	}

}

abstract class Vehiclee {

	void showColor() {
		System.out.println("Vehicle color is Black");
	}

	public abstract int getWheels();

	abstract double getPrice();
}

class Bikee extends Vehiclee{

	@Override
	public int getWheels() {
		return 2;
	}

	@Override
	double getPrice() {

		return 45000;
	}
}

public class Question2 {

	public static void main(String[] args) {

		Vehiclee bike = new Bikee();
		bike.showColor();
		System.out.println("Bike has " + bike.getWheels() + " wheels.");
	}

}
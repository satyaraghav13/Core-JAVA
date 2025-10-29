interface Vehicle {
	public abstract int getWheels();
	void showColor(); // implicitly public abstract
}

abstract class Car implements Vehicle {
	@Override
	public int getWheels() {
		return 4;
	}

	// still abstract, so subclass must implement
	abstract public void showColor();
}

class Honda extends Car {
	@Override
	public void showColor() {
		System.out.println("Red");
	}
}

public class Question1 {
	public static void main(String[] args) {
		Vehicle myCar = new Honda();
		System.out.println("Wheels: " + myCar.getWheels());
		myCar.showColor();
	}
}

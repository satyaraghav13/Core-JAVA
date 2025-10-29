interface Vehicleee {

	int i=10; // by default public static final ;

	public final static int j =15 ;

	public abstract int getWheels();

	void showColor();

}


interface A{
	public abstract int getWheels();

}

class D implements A,Vehicleee{

	@Override
	public int getWheels() {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public void showColor() {
		// TODO Auto-generated method stub
		
	}
	
}



public class Question3 {

	public static void main(String[] args) {
		System.out.println(Vehicleee.i);

		System.out.println(Vehicleee.j);
	}

}
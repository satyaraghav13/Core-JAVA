
interface Vehiclee {

	int i=10; // by default public static final ;

	public final static int j =15 ;

	public abstract int getWheels();

	void showColor();

}

public class Question2 {

	public static void main(String[] args) {
		System.out.println(Vehiclee.i);

		System.out.println(Vehiclee.j);
	}

}
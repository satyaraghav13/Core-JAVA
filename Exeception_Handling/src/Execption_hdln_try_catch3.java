
class A {
	static {
		System.out.println("A static block");

	}
}

public class Execption_hdln_try_catch3 {

	public static void main(String[] args) {

		try {
			Class.forName("A");

		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}

	}
}
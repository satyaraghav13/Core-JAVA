class AC {
	static {
		System.out.println("A static block");

	}
}

public class Exeception_Handling_try_catch5 {

	static void m() throws ClassNotFoundException {

		Class.forName("AB");
	}

	public static void main(String[] args) {

		try {
			m();
		}
		catch (ClassNotFoundException e) {
			System.out.println("Class not found: " + e.getMessage());
		}
		
		System.out.println("End of main method");

	}
}
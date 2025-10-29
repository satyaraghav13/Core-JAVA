
public class Exeception_handling_TRY_CATCH6 {

	public static void main(String[] args) {

		try {
			System.out.println(10 / 2);

			// risky Code that may throw an exception
		} catch (ArithmeticException e) {

			System.out.println("Handled ArithmeticException: " + e.getMessage());
			// handling code
		}

	}
}
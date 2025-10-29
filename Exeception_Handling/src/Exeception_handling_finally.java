
import java.util.InputMismatchException;
import java.util.Scanner;

public class Exeception_handling_finally {

	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);
		
		try {

			System.out.println("Enter a Number: ");
			int number = scanner.nextInt();

			System.out.println(10 / 0);

			
		
			// risky Code that may throw an exception
		} catch (ArithmeticException e) {

			// handling code
		}
		finally {
			System.out.println("Clean up code executed ");
			scanner.close();
			// This block always executes, whether an exception occurs or not
		}
	
	}
}
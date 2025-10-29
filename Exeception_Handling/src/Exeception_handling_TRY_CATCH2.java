
import java.util.InputMismatchException;
import java.util.Scanner;

public class Exeception_handling_TRY_CATCH2 {

	public static void main(String[] args) {

		int n1 = 0, n2 = 0;
		Scanner sc = new Scanner(System.in);

		try {
			System.out.println("Enter first number: ");
			n1 = sc.nextInt();
			System.out.println("Enter second number: ");
			n2 = sc.nextInt();

		} catch (InputMismatchException e) {
			System.out.println(e.getMessage());
		}
		
		try {
			int div = n1 / n2;

		} catch (ArithmeticException e) {
			e.printStackTrace();

		}

	}

}
import java.util.Scanner;

class AgeException extends Exception {

	public AgeException(String message) {
		super(message);
	}
}

public class UserDefineExececption {

	static void m() throws AgeException {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Your Age");
		int age = sc.nextInt();

		if (age < 18) {
			throw new AgeException("Invalid Age");
		} else {
			System.out.println("You are Elligible");
		}
	}

	public static void main(String[] args) throws AgeException {
	
		m();
		

	}
}
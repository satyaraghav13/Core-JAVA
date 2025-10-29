import java.util.Scanner;

public class Exeception_handling_TRY_CATCH {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter first number: ");
		int n1 = sc.nextInt();
		System.out.println("Enter second number: ");
		int n2 = sc.nextInt();

		int sum = n1 + n2;
		int sub = n1 - n2;
		int mul = n1 * n2;
		int div = 0;
		 System.out.println("Sum: " + sum);
         System.out.println("Subtraction: " + sub);
         System.out.println("Multiplication: " + mul);
		try {
			div = n1 / n2;
			   System.out.println("division: " + div);
		} catch (ArithmeticException e) {
			e.printStackTrace();
			

			
//			System.out.println(e.getMessage());
			//System.out.println("Division by zero is not allowed. Please enter a non-zero second number.");
		
		} 
		
		

//		System.out.println("Sum of " + n1 + " and " + n2 + " is: " + sum);
//		System.out.println("Subtraction of " + n1 + " and " + n2 + " is: " + sub);
//		System.out.println("Multiplication of " + n1 + " and " + n2 + " is: " + mul);
//		System.out.println("Division of " + n1 + " and " + n2 + " is: " + div);

	}

}
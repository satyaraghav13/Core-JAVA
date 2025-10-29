import java.util.Scanner;
class heronsFormula{
	public static void main(String [] args){
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter the side A of triangle: ");
	double a=sc.nextDouble();
	System.out.println("Enter the side B of triangle: ");
	double b=sc.nextDouble();
	System.out.println("Enter the side C of triangle: ");
	double c=sc.nextDouble();
	double s=(a+b+c)/2;
	double S=s*(s-a)*(s-b)*(s-c);
	double Area=Math.sqrt(S);
	System.out.println("Area of triangle by heron's formula: "+Area);


	

	
	}
}
import java.util.Scanner;
class SiCi{
	public static void main(String [] main){
		Scanner sc= new Scanner(System.in);
		char c;
		do{
			System.out.println("enter the principal amount");
			double p=sc.nextDouble();
			System.out.println("enter the annual rate");
			double r=sc.nextDouble();
			System.out.println("enter the time(in Years)");
			double t=sc.nextDouble();
			double si=(p*r*t)/100;
			double amount = p*Math.pow((1+r/100),t);
			double ci= amount- p;
			System.out.println("The Simple Interest is "+si);
			System.out.println("The Compund Interest is "+ci);
			c = sc.next().charAt(0);

		}while(c=='y'||c=='Y');
	}
}
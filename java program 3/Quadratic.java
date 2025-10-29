import java.util.Scanner;
class Quadratic{
	public static void main(String[]args){
		Scanner sc = new Scanner(System.in);
		char ch;
		do{
			System.out.println("Enter the a: ");
			double a= sc.nextDouble();
			System.out.println("Enter the b: ");
			double b=sc.nextDouble();
			System.out.println("Enter the c: ");
			double c=sc.nextDouble();
			double d= (b*b)-(4*a*c);

			if(d>0){
				double sqrRootD=Math.sqrt(d);
				double  alpha =(-b+sqrRootD)/(2*a);
				double  beta =(-b-sqrRootD)/(2*a);
				System.out.println("alpha is : "+alpha);
				System.out.println("beta is : "+beta);
			}
			if(d==0){
				double root=-b/(2*a);
				System.out.println("Roots are real and same :");
				System.out.println("Alpha is : "+ root);
				System.out.println("Beta is : "+ root);
			}
			if(d<0){
				System.out.println("complex roots");
			}
			System.out.println("if you want check root again type YES");
			ch=sc.next().charAt(0);

		}
		while(ch=='y'||ch=='Y');
	}
}
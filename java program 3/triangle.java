import java.util.Scanner;
class triangle{
	public static void main(String [] args ){
		Scanner sc = new Scanner(System.in);
		char c;
		do{
			System.out.println("enter the side A");
			double a= sc.nextDouble();
			System.out.println("enter the side B");
			double b= sc.nextDouble();
			System.out.println("enter the side D");
			double d= sc.nextDouble();
	
			if(a+b>d&&a+d>b&&b+d>a){
				System.out.println("triangle is possible");
			double s=(a+b+d)/2;
		        double area= Math.sqrt(s*(s-a)*(s-b)*(s-d));
        	        System.out.println("area of triangle is : "+area);

			}
			else{
				System.out.println("triangle is not possible");
			}
			System.out.println("if you want to calculate area again");
			c= sc.next().charAt(0);

		}
		while(c=='y'||c=='Y');
	}
}
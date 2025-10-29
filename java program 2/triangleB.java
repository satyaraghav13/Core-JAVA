import java.util.Scanner;
class triangleB{
	public static void main(String [] args){
	Scanner sc = new Scanner(System.in);
	System.out.println("enter the side A");
	double a= sc.nextDouble();
	System.out.println("enter the side B");
	double b= sc.nextDouble();
	System.out.println("enter the side C");
	double c= sc.nextDouble();
	
	if(a+b>c&&a+c>b&&b+c>a){
		System.out.println("triangle is possible");
		double s=(a+b+c)/2;
	       double area= Math.sqrt(s*(s-a)*(s-b)*(s-c));
                System.out.println("area of triangle is : "+area);

	}
	else{
		System.out.println("triangle is not possible");
	}
	sc.close();
	}
	

}
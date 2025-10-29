import java.util.Scanner;
public class Area_perimeter_Circle {

	public static void main(String[] args) {
		
	
				Scanner sc=new Scanner(System.in);
				
				System.out.println("Enter Radius : ");
				double r= sc.nextDouble();
				
				
				
				double area =Math.PI*r*r;
				double perimeter= 2*Math.PI*r;
				 System.out.println("Area  of Circle : " + area);
				 System.out.println("Perimeter of Circle : " + perimeter);

	}

}

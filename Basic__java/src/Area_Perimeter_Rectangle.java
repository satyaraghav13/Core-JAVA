import java.util.Scanner;
public class Area_Perimeter_Rectangle {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter the length : ");
		double length = sc.nextDouble();
		
		System.out.println("Enter the height : ");
		double height = sc.nextDouble();
		
		double area = length* height;
		double perimeter= 2*( length* height);
		 System.out.println("Area  of rectangle : " + area);
		 System.out.println("Perimeter of rectangle : " + perimeter);
		 
		
		

	}

}

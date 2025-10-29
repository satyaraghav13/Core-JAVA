import java.util.Scanner;
public class Area_Triangle {

	public static void main(String[] args) {
		
		
				Scanner sc=new Scanner(System.in);
				
				System.out.println("Enter the base : ");
				double base = sc.nextDouble();
				
				System.out.println("Enter the height : ");
				double height = sc.nextDouble();
				
				double area = base* height;
				
				 System.out.println("Area  of triangle : " + area);
//				 System.out.println("Perimeter of triagnle : " + perimeter);

	}

}

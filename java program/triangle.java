import java.util.Scanner;
class triangle{
	public static void main(String [] args){
	Scanner sc= new Scanner(System.in);
	System.out.println("enter the base. :");
	float base= sc.nextFloat();
	System.out.println(" enter the height :");
	float height = sc.nextFloat();
	float area=0.5f*base*height;
	System.out.println("area of triangle : "+ area);

	}
}
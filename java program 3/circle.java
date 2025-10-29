import java.util.Scanner;
class circle{
	public static void main(String [] args){
		Scanner sc= new Scanner(System.in);
		char c;
		do{
			System.out.println("enter the circle radius. :");
			float radius= sc.nextFloat();
			float perimeter= 2*3.14f*radius;
			float area=3.14f*(radius*radius);
			System.out.println("perimeter of circle : "+ perimeter);
			System.out.println("area of circle : "+ area);
			System.out.println("if you want to calculate the area and circumference of again enter YES");
			c= sc.next().charAt(0);
			

		}while(c=='y'||c=='Y');
	}
}
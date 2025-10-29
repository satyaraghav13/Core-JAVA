import java.util.Scanner;
class rectangle {
	public static void main(String [] args){
		Scanner sc = new Scanner(System.in);
		char c;
		do{
			System.out.println("enter the length");
			double length=sc.nextInt();
			System.out.println("enter the breadth");
			double breadth= sc.nextInt();
			double area= length*breadth;
			double perimeter= 2*(length+breadth);
			System.out.println("area is "+area);
			System.out.println("perimeter is "+perimeter);
			System.out.println("if you want  calculate area again enter Yes");
			c = sc.next().charAt(0);
		}while(c=='y'||c=='Y');

		

	}
}
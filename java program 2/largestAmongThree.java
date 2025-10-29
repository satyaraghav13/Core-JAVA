import java.util.Scanner;
class largestAmongThree{
	public static void main(String [] args){
	Scanner sc= new Scanner (System.in);
	System.out.println("Enter the first no : ");
	int a= sc.nextInt();
	System.out.println("Enter the second no : ");
	int b= sc.nextInt();
	System.out.println("Enter the third no : ");
	int c= sc.nextInt();

	int largest=0;
	if(a==b && b==c){
		largest = a;
		}
	else if(a>=b&&a>=c){
		largest = a;
		}
	else if(b>=a&&b>=c){
		largest = b;
		}
	else if(c>=a&&c>=b){
		largest = c;
		}

  	System.out.println("the largest no. is "+ largest);
	
	}
}
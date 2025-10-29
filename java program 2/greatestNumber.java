import java.util.Scanner;
class greatestNumber{
public static void main(String[] args){
	Scanner sc= new Scanner(System.in);
	System.out.println("Enter the first no.");
	int a=sc.nextInt();
	System.out.println("enter the second no.");
	int b=sc.nextInt();
	if(a<b){
		System.out.println("second is greater");		
	}
	else if(a==b){
		System.out.println("both are equal");
	}
	else{
		System.out.println("first is greater");
	}

	}
}
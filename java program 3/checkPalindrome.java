import java.util.Scanner;
class checkPalindrome{
	public static void main(String [] args){
		Scanner sc= new Scanner(System.in);
		System.out.println("enter the no.  ");
		int num = sc.nextInt();
		int num2=num;
		int reversed=0;
		while(num>0){
			int digit= num%10;
			reversed=reversed*10+digit;
			num= num/10;
		}
		if(num2==reversed){
			System.out.println("it is pallindrome");
		}
		else{
			System.out.println("it not is pallindrome");
		}
	}
}
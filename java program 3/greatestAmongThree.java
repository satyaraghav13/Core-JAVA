import java.util.Scanner;
class greatestAmongThree{
	public static void main(String [] args){
		char ch;
		Scanner sc = new Scanner(System.in);
		do{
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
			
			System.out.println("if you want to check again type YES");
			ch = sc.next().charAt(0);
			
		}
		while(ch=='y'||ch=='Y');
	}
}
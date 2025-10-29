import java.util.Scanner;
class smallestAmongThree{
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

			int smallest=0;
			if(a==b && b==c){
				smallest = a;
			}
			else if(a<=b&&a<=c){
				smallest = a;
			}
			else if(b<=a&&b<=c){
				smallest = b;
			}
			else if(c<=a&&c<=b){
				smallest = c;
				}
	
		  	System.out.println("the smallest no. is "+ smallest);
			
			System.out.println("if you want to check again type YES");
			ch = sc.next().charAt(0);
			
		}
		while(ch=='y'||ch=='Y');
	}
}
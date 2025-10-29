import java.util.Scanner;
class checkPrime{
	public static void main(String [] arg){
		Scanner sc = new Scanner (System.in);
		
		char ch;
		do{
		System.out.println("Enter the no. ");
		int num= sc.nextInt();
		boolean isprime = true;
		if(num<=1){
			isprime= false;
		}
		else{
		for(int i=2;i<num;i++){
			if(num%i==0){
				isprime= false;
				break;
			}
		}
		}
		if(isprime==true)
			System.out.println("prime");
		else
			System.out.println(" not prime");
			
		System.out.println("if you want check again type YES");
		ch= sc.next().charAt(0);
		}
		while(ch=='y'||ch=='Y');
	}
}
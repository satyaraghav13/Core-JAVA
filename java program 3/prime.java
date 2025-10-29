import java.util.Scanner;
class prime{
	public static void main(String [] args){
		Scanner sc = new Scanner (System.in);
		System.out.println("enter the no. ");
	        int num=sc.nextInt();
		
		for(int i=2;i<=num;i++){
			boolean isprime= true;
			for(int j=2 ;j<=i-1;j++){
				if(i%j==0){
					isprime = false;
					break;
				}
			
			}
			if(isprime){
				System.out.print(i+" ");
			}
		}


	}
}
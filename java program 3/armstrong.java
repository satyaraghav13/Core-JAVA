import java.util.Scanner;
class armstrong{
	public static void main(String [] args){
		Scanner sc = new Scanner (System.in);
		int num = sc.nextInt();
		int digits=0;
		int sum = 0;
		int temp= num;
		while(temp>0){
			digits++;    			// increasing digit count 
			temp=temp/10;			//  removing last element

		}
		temp = num;
		while(temp>0){
			int digit= temp%10; 		 //  getting last digit
			sum += Math.pow(digit,digits); 	 //  add digit^digits to sum
			temp = temp / 10 ;    		 // remove the last digit
		}
			

		if(sum==num){
			System.out.println(" it is armstrong number");
		}
		else{
			System.out.println("it is not armstrong number");
		}
		
		

	}
}
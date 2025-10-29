class palindrome{
	public static void main(String [] args){
		for(long i=1;i<=50000;i++){
			long reversed=0;
			long num=i;
			while(num>0){
				long digit= num%10;
				reversed= reversed*10+digit;
				num=num/10;
			}
			if(i==reversed){
				System.out.println(" palindrome series : "+i+" ");
			}
				
			
		}
	}
}
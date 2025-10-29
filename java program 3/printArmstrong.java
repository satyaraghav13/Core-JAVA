class printArmstrong{
	public static void main(String [] args){
		for(long i = 1 ;i<=50000;i++){
			long digits=0;
			long temp=i;
			long sum=0;
			while(temp>0){
				digits++;
				temp=temp/10;
			}
			temp =i;
			Boolean isarmstrong=false;
			while(temp>0){
				long digit= temp%10;
				sum=sum+(long)Math.pow(digit,digits);
				temp=temp/10;
			}
			if(sum==i){
				isarmstrong = true;
			}
			if(isarmstrong){
				System.out.println(i);
			}
		}
		
	}
}
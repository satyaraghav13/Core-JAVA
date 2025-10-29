class Question32{
	public static void main(String [] args){
		for(int i=5;i>=1;i--){
			for(int k=1;k<=5-i;k++){
				System.out.print(" "+" ");	
			}
			for(int j=1;j<=i;j++){
				System.out.print(i+" ");
			}
			System.out.println();	
		}
		for(int i =2;i<=5;i++){
			for(int j=1;j<=5-i;j++){
				System.out.print(" "+" ");
			}
			for(int k=6-i;k<=5;k++){
				System.out.print(i+" ");
			}
			System.out.println();
		}
	}
}
class Question29{
	public static void main(String [] args){
		for(int i=1;i<=5;i++){
			for(int j=1;j<=i-1;j++){
				System.out.print(" "+" ");	
			}
			for(int k=i;k<=5;k++){
				System.out.print(k+" ");
			}
			System.out.println();	
		}
		for(int i=1;i<=4;i++){
			for(int j=1 ;j<=4-i;j++){
				System.out.print(" "+" ");
			}
			for(int k=5-i;k<=5;k++){
				System.out.print(k+" ");
			}
			System.out.println();
		}
	}
}
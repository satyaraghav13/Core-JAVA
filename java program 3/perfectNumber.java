import java.util.Scanner;
class perfectNumber{
	public static void main(String [] args){
		Scanner sc = new Scanner(System.in);
		System.out.println(" enter the no.");
		int num = sc.nextInt();
		System.out.println("perfect no. are : ");
		for(int i=1;i<=num;i++){
			int count =0;
			Boolean isperfect= false;
			for(int j=1;j<=i-1;j++){
				if(i%j==0){
					count+=j;
				}
		
			}
			if(count == i){
			 isperfect= true;
			}
			if(isperfect){

				System.out.print(i+" ");
			}
		}

		
	}
}
import java.util.Scanner;
class leapYear{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		char c;	
		do{
			System.out.println("enter the year : ");
			int year = sc.nextInt();
			Boolean isleap= false;
			if(year%4==0){
				if(year%100==0){
					if(year%400==0){
						isleap =true;
					}
				else{
					isleap= false;	
				}
			}
			   else{
				isleap = true ;
			}
			}else{
			isleap= false;
			}
			 if(isleap==true)
				System.out.println("This Year is Leap Year");
			 else
				System.out.println("This Year is not Leap Year");
			System.out.println("if you want to check again type YES");
			c = sc.next().charAt(0);

		}
		while(c=='y'||c=='Y');
		
	}
}
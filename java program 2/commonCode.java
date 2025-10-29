import java.util.Scanner;
class commonCode{
	public static void main(String [] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Press 1 for Greatest Number \n Press 2 Largest Number Among Three\n Press 3 Leap Year\n Press 4 for Odd or Even \n Press 5 for Triangle Area");			int ch = sc.nextInt();
		switch(ch){
		case 1:
			System.out.println("Enter the first no.");
			int a=sc.nextInt();
			System.out.println("enter the second no.");
			int b=sc.nextInt();
			if(a<b){
			System.out.println("second is greater");		
			}
			else if(a==b){
			System.out.println("both are equal");
			}
			else{
			System.out.println("first is greater");
			}
			
			break;
		case 2:
			System.out.println("Enter the first no : ");
			int a1= sc.nextInt();
			System.out.println("Enter the second no : ");
			int b1= sc.nextInt();
			System.out.println("Enter the third no : ");
			int c1= sc.nextInt();

			int largest=0;
			if(a1==b1 && b1==c1){
				largest = a1;
			}
			else if(a1>=b1&&a1>=c1){
				largest = a1;
			}
			else if(b1>=a1&&b1>=c1){
				largest = b1;
			}
			else if(c1>=a1&&c1>=b1){
				largest = c1;
			}

  			System.out.println("the largest no. is "+ largest);
			
			break;
		case 3:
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
			
			break;
		case 4:
			
			System.out.println("Enter the number : ");
			int a4 = sc.nextInt();
			if(a4%2==0)
				System.out.println("no. is  even");
			else
				System.out.println("no. is  odd");


			break;
		case 5:
			System.out.println("enter the side A");
			double a5= sc.nextDouble();
			System.out.println("enter the side B");
			double b5= sc.nextDouble();
			System.out.println("enter the side C");
			double c5= sc.nextDouble();
	
			if(a5+b5>c5&&a5+c5>b5&&b5+c5>a5){
				System.out.println("triangle is possible");
				double s=(a5+b5+c5)/2;
	       			double area= Math.sqrt(s*(s-a5)*(s-b5)*(s-c5));
                		System.out.println("area of triangle is : "+area);

			}
			else{
				System.out.println("triangle is not possible");
			}
			
			break;
		default:
			System.out.println("Invalid Input");


		}
	}
}
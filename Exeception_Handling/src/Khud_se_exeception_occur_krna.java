
public class Khud_se_exeception_occur_krna {

	public static void main(String[] args) {
		
		
				
				Exception ob=new Exception();
				
				//	ArithmeticException ob=new ArithmeticException();
					try {
						throw ob;
					}
					catch (Exception e) {
						System.out.println("Handle Exception");
				}
					
					
				
			}
}
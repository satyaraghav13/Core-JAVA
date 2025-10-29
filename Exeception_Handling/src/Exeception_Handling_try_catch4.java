class AB{
	static {
		System.out.println("A static block");

	}
}

public class Exeception_Handling_try_catch4 {

	static void m() {
//		try {
//			Class.forName("A");
//
//		} catch (ClassNotFoundException e) {
//			e.printStackTrace();
//		}
	}

	public static void main(String[] args) {

//		m();

		try {
			Class.forName("A");

		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}

	}
}




	class P {
		final void marry() {
			System.out.println("P's marry");
		}
	}

	class C extends P {

		

	}

	public class  Question6 {

		public static void main(String[] args) {

			C c = new C();
			c.marry();
		}

	}
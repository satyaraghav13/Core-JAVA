

public class Question5 {

	

		final int i = 10;

		public static void main(String[] args) {

			Question5 t = new Question5();
		//	t.i = 20; // This line will cause a compilation error because 'i' is final and cannot be reassigned.
			System.out.println(t.i);

		}

	}
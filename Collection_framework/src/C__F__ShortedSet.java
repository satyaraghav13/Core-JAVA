

import java.util.SortedSet;
import java.util.TreeSet;



public class C__F__ShortedSet {

	public static void main(String[] args) {



		SortedSet<Integer> set = new TreeSet<>();

		set.add(10);
		set.add(30);
		set.add(5);
		set.add(50);
		set.add(30);

		System.out.println(set);
	}
}
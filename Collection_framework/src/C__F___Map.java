import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.WeakHashMap;

public class C__F___Map {

	public static void main(String[] args) {
     
		
		//HashMap
		
//		Map<Integer  , String> map = new HashMap<>();
//		map.put(1, "Sudhir");
//		map.put(2, "Amit");
//		map.put(3, "Satya");
//		System.out.println(map);

		
		
//		LinkedHashMap
//		Map<String, Integer> map = new LinkedHashMap<>();		
//		map.put("Sudhir", 1);
//		map.put("Amit", 2);
//		map.put("Satya", 3);
//		System.out.println(map);
		
		  
		
//		IdentityHashMap
//		Map<String, Integer> map = new IdentityHashMap<>();			
//
//		String s1 = new String("Sonu");
//		String s2 = new String("Sonu");
//		
//		String s1 = "Sonu";
//		String s2 = "Sonu";
//		
//		
//		map.put("Sudhir", 1);
//		map.put("Amit", 2);
//		map.put(s1, 9);
//		map.put(s2, 10);
//		System.out.println(map);
	
		
		
				

//	    TreeMap
		Map<String, Integer> map = new TreeMap<>();
		String s1 = new String("Sonu");
		String s2 = new String("Sonu");
		map.put("Sudhir", 1);
		map.put("Amit", 2);
		map.put(s1, 9);
		map.put(s2, 10);
		System.out.println(map);
	

	}

}
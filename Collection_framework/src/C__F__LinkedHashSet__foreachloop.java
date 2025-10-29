import java.util.LinkedHashSet;
import java.util.Set;

public class C__F__LinkedHashSet__foreachloop {
    public static void main(String[] args) {
    	
    	LinkedHashSet <Integer> set=new LinkedHashSet();
    	  
    	set.add(10);
    	set.add(20);
    	set.add(30);
    	set.add(40);
    	set.add(10);
	

    	
    for(int i :set) {
    	
    	System.out.println(i);
    	
    }}
}

import java.awt.geom.QuadCurve2D;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.ListIterator;
import java.util.Queue;
import java.util.Vector;

public class C__F__Queue {

	public static void main(String[] args) {
		
//		 Vector v=new Vector();
//		 v.add(10);
//		 v.add(60);
//		 v.add(80);
//		 
//		 Enumeration  e=v.elements();
//		 
//		 
//		 while(e.hasMoreElements()) {
//			 System.out.println(e.nextElement());
//		 }
		 
		 
//		 Iterator itr=v.iterator();
//		 
//		 while(itr.hasNext()) {
//			 System.out.println(itr.next());
//			 itr.remove();
//		 }
//		 
//		 System.out.println(v);
		
		
//		ArrayList  al=new ArrayList();
//		al.add(10);
//		al.add(20);
//		al.add(60);
//		
//		ListIterator  itr=al.listIterator();
//		
//		while(itr.hasNext()) {
//			System.out.println(itr.next());
//		}
//		System.err.println("-------------------------------");
//		while(itr.hasPrevious()) {
//			System.out.println(itr.previous());
//		}
		
		
		LinkedList queue=new LinkedList();
		
		queue.offer(10);
		queue.offer(60);
		
		System.out.println(queue.remove());
		System.out.println(queue.remove());
		
	}

}
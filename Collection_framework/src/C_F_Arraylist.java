
//Array List kaam kaise krta hai hai 


import java.util.ArrayList;

class MyArrayList {

	private final int DEFAULT_CAPACITY = 5;

	private int[] elements;
	private int size = 0;

	public MyArrayList() {
		this.elements = new int[DEFAULT_CAPACITY];
	}

	
	public MyArrayList(int initialCapacity) {
		
		this.elements = new int[initialCapacity];
	}
	
	public void add(int element) {

		if (size == elements.length) {
			resize();
		}

		elements[size++] = element;

	}

	private void resize() {

		int newArraySize = elements.length * 2;

		int[] newElements = new int[newArraySize];

		for (int i = 0; i < elements.length; i++) {
			newElements[i] = elements[i];
		}
		elements = newElements;

	}

	@Override
	public String toString() {

		StringBuffer sb = new StringBuffer("[");

		for (int i = 0; i < size; i++) {
			sb.append(elements[i] + ", ");
		}
		sb.append("]");
		return sb.toString();
	}
}

public class C_F_Arraylist {

	public static void main(String[] args) {

		MyArrayList al = new MyArrayList(50);

		al.add(10);
		al.add(20);
		al.add(30);
		al.add(40);
		al.add(50);
		al.add(60);
		al.add(70);
		al.add(80);
		al.add(90);
		al.add(10);
		al.add(20);
		al.add(30);
		al.add(40);
		al.add(50);
		al.add(60);
		al.add(70);
		al.add(80);
		al.add(90);

		System.out.println(al);
		
		

	}

}
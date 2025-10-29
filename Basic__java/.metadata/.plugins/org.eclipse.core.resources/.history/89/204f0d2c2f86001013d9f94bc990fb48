
	

		import java.util.TreeSet;

		class Student implements Comparable {
			int id;
			String name;

			public Student(int id, String name) {
				this.id = id;
				this.name = name;
			}

			@Override
			public String toString() {
				return "Student [id=" + id + ", name=" + name + "]";
			}

			@Override
			public int compareTo(Object o) {
				
				Student newObj=(Student)o;
				
				//return new Integer(this.id).compareTo(newObj.id);
				return this.name.compareTo(newObj.name);
				
//				if(this.id==newObj.id) return 0;
//				else if(this.id>newObj.id) return 1;
//				else return -1;

			}

		}

public class C___F__TreeSet {

	public static void main(String[] args) {
	

				TreeSet t = new TreeSet();

				Student s1 = new Student(1, "Sudhir");
				Student s2 = new Student(2, "Aman");
				Student s3 = new Student(3, "Sonu");

				t.add(s1);
				t.add(s3);
				t.add(s2);
				
				System.out.println(t);
			}
		}
package arraylist1;

import java.util.ArrayList;
import java.util.Iterator;

public class Student1Main {
	
	public static void main(String[] args) {
		ArrayList<Student1> a=new ArrayList<Student1>();
		
		a.add(new Student1("maritu",44));
		
		Student1 a1=new Student1("Maroti", 45);
		Student1 a2=new Student1("kishan", 12);
		Student1 a3=new Student1("kadat", 63);
		Student1 a4=new Student1("jj", 98);
		a.add(a1);
		a.add(a2);
		a.add(a3);
		a.add(a4);
		
		Student1Main.Add(a);
		
	}
	
	public static void Add(ArrayList<Student1> p) {
		Iterator<Student1> a1=p.iterator();
		while(a1.hasNext()) {
			Student1 aa=a1.next();
			System.out.println(aa);
		}
	}

}

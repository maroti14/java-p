package comperator___1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public class Student implements Comparable<Student> {
	
	private static String  name;
	private static int age;
	private static List<Student> Stude_list =new ArrayList<Student>();
	
	public Student() {
		
	}
	public Student(String name,int age) {
		this.name=name;
		this.age=age;
		Stude_list.add(this);
	}
	
	public static void Sort() {
		Collections.sort(Stude_list);
	}
	
	public static void PrintLi() {
		Iterator<Student> a1=Stude_list.iterator();
		while(a1.hasNext()) {
			Student s=a1.next();
			System.out.println("Name --> "+s.name+"Age--> "+s.age);
		}
	}


	@Override
	public int compareTo(Student o) {
		if(this.age>o.age) 
			return 1;
		else if(this.age<o.age)
			return -1;
		else 
			return 0;
	}
	
	

}

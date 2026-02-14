package arraylist1;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

public class Student_Info {
	
	private String name;
	private double sal;
	private String Dept;
	
	public Student_Info() {
		
	}
	
	public Student_Info(String name,double sal,String Dept) {
		this.name=name;
		this.sal=sal;
		this.Dept=Dept;
	}
	
	ArrayList<Student_Info> s=new ArrayList<Student_Info>();
	
	void Accept() {
		
		int i=0;
		while(i<2) {
			Scanner sc=new Scanner(System.in);
			System.out.println("enter Name");
			name=sc.next();
			System.out.println("Enter Sal");
			sal=sc.nextDouble();
			System.out.println("Enter Dept");
			Dept=sc.next();
			s.add(new Student_Info(name, i, Dept));
			i++;
		}
		
		Iterator<Student_Info> a1=s.iterator();
		while(a1.hasNext()) {
			Student_Info a2=a1.next();
			System.out.println(a2);
		}
		
	}

	@Override
	public String toString() {
		return "Student_Info [name=" + name + ", sal=" + sal + ", Dept=" + Dept + ", s=" + s + "]";
	}
	

}

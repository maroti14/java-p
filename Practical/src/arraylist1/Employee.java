package arraylist1;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

public class Employee {
	private int id;
	private int mark;
	private String name;
	
	public Employee() {
		
	}
	
	public Employee(int id,int mark,String name) {
		this.id=id;
		this.mark=mark;
		this.name=name;
	}
	
	ArrayList<Employee> a=new ArrayList<Employee>();
	
	public void Accept() {
		int i=0;
		while(i<2) {
			Scanner sc=new Scanner(System.in);
			System.out.println("enter id");
			id=sc.nextInt();
			System.out.println("Enter Mark");
			mark=sc.nextInt();
			System.out.println("Enter name");
			name=sc.next();
			
			a.add(new Employee(id, mark, name));
			i++;
		}
		
		Iterator<Employee> a1=a.iterator();
		while(a1.hasNext()) {
			System.err.println(a1.next());
		}
		
	}

	@Override
	public String toString() {
		return "Employee [id=" + id + ", mark=" + mark + ", name=" + name + ", a=" + a + "]";
	}
	
	
}

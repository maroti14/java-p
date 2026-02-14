package arraylist1;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

public class Stu {
	String name;
	int sal;
	
	public  Stu() {
		
	}
	
	public Stu(String name,int sal) {
		this.name=name;
		this.sal=sal;
	}
	
	ArrayList<Stu> a1=new ArrayList<Stu>();
	
	void Addvalue() {
		Scanner sc=new Scanner(System.in);
		int i=0;
		while(i<2) {
			System.out.println("Enter name");
			name=sc.next();
			System.out.println("Enetter SAl");
			sal=sc.nextInt();
			a1.add(new Stu(name, sal));
			i++;
		}
		Iterator<Stu> aa=a1.iterator();
		while(aa.hasNext()) {
			System.out.println(aa.next());
		}
		
	}
	
	/*void Show() {
		System.out.println("Name - > "+this.name);
		System.out.println("Sal - > "+this.sal);
	}*/
	
	public String toString() {
		return "[ Name - > "+name+ "]"+"[ Sal - > "+sal +"]";
	}
	
	
	
	
	public static void main(String[] args) {
		Stu a=new Stu();
		a.Addvalue();
	}
	
}

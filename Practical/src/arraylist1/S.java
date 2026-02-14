package arraylist1;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

public class S {
	
	String name;
	int sal;
	
	public S(String name,int sal) {
		this.name=name;
		this.sal=sal;
	}
	
	public S() {
		
	}
	
	ArrayList<S> a1 = new ArrayList<S>();
	
	void Add() {
		Scanner sc =new Scanner(System.in);
		int i=0;
		while(i<2) {
			System.out.println("Enter Name");
			name=sc.next();
			System.out.println("Enter Salary");
			sal=sc.nextInt();
			a1.add(new  S(name, sal));
			i++;
		}
		
		Iterator<S> a2 =a1.iterator();
		while(a2.hasNext()) {
			System.out.println(a2.next());
		}
	}
	
	public String toString() {
		return "[Name "+name+" salary "+ sal +"]";
	}
	
	public static void main(String[] args) {
		S a7 = new S();
		
		a7.Add();
	}

}

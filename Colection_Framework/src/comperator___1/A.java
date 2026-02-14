package comperator___1;

import java.util.ArrayList;
import java.util.Scanner;



public class A {
	
	String name;
	int mark;
	String city;
	
	public A() {
		
	}
	
	public A(String name ,int mark,String city) {
		this.name=name;
		this.mark=mark;
		this.city=city;
	}
	
	ArrayList<A> a1=new ArrayList<A>();
	
	void Accept() {
		Scanner sc=new Scanner(System.in);
		int i=0;
		while(i<2) {
			System.out.println("Enter name");
			name=sc.nextLine();
			mark=sc.nextInt();
			city =sc.nextLine();
			a1.add(new A(name, mark, city));
			i++;
		}
	}
	
	

}

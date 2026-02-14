package encapsulation;

import java.util.Scanner;

public class Person {
	
	private String name;
	private int num;
	
	public Person() {
		
	}
	
	public Person(String name,int num) {
		this.name=name;
		this.num=num;
	}
	
	
	public void setName(String name) {
		this.name=name;
	}
	
	public String getName() {
		return name;
	}
	
	public void setNum(int num) {
		this.num=num;
	}
	
	public int getNum() {
		return num;
	}
	
	void add() {
		Scanner sc= new Scanner(System.in);
		System.out.println("enter name");
		name=sc.next();
		System.out.println("enter num");
		num=sc.nextInt();
		System.out.println("name===> "+this.name);
		System.out.println("num====> "+this.num);
	}
	

	@Override
	public String toString() {
		return "Person [name=" + name + ", num=" + num + "]";
	}
	

}

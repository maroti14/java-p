package hom06_06;

import java.util.Scanner;

public class Person {
	
	private  String name;
	private  int id;
	
	public Person() {
		
	}
	
	public Person(String name ,int id) {
		this.name=name;
		this.id=id;
	}
	
	public   void AcceptValue() {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Name ");
		name=sc.next();
		System.out.println("Enter Id");
		id=sc.nextInt();
	}
	
	public  void Show() {
		System.out.println("Name----> "+name);
		System.out.println("Id------> "+id);
	}
	@Override
	public String toString() {
		return "Person [name=" + name + ", id=" + id + "]";
	}

	public static void main(String[] args) {
		Person p=new Person("Maroti", 12);
		System.out.println(p);
		
		p.AcceptValue();
		p.Show();
	}
	
}

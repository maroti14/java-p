package homework;

import java.util.Scanner;

public class PersonEmp  {
	String name;
	int age;
	public PersonEmp() {
		
	}
	public PersonEmp(String name, int age) {
		this.name = name;
		this.age = age;
	}
	
	void setname(String name) {
		this.name=name;
	}
	String getname() {
		return name;
	}
	
	void setage(int age) {
		this.age=age;
	}
	
	int getage() {
		return age;
	}
	
	void show() {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter name p-->");
		name=sc.next();
		System.out.println("enter age p-->");
		age=sc.nextInt();
		
	}

	@Override
	public String toString() {
		return "PersonEmp [name=" + name + ", age=" + age + "]";
	}
	
	
	
}

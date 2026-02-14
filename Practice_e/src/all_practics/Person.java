package all_practics;

import java.util.Scanner;

public class  Person extends Employee {
	
	
	private String name;
	private int age;
	private String dept;
	
	public  Person() {
		
	}
	public Person(String surname, int sal, String name, int age, String dept) {
		
		super(surname, sal);
		
		this.name = name;
		this.age = age;
		this.dept = dept;
	}
	
	
	public void setName(String name) {
		this.name=name;
	}
	
	public String getName() {
		return name;
	}
	
	public void setAge(int age) {
		this.age=age;
	}
	
	public int getAge() {
		return age;
	}
	
	public void setDept(String dept) {
		this.dept=dept;
	}
	
	public String getDept() {
		return dept;
	}
	
	public void Accept() {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Name ");
		name=sc.next();
		System.out.println("Enter Age ");
		age=sc.nextInt();
		System.out.println("Enter dept");	
		dept=sc.next();
		
	}
	public void show() {
		System.out.println("Name - > "+name);
		System.out.println("Age - > "+age);
		System.out.println("Dept - > "+dept);
	}
	/*public String toString() {
		return "[ NAME "+ name +" AGE "+ age +" DEPT "+ dept+" ]";
	}*/
	@Override
	public String toString() {
		return "Person [name=" + name + ", age=" + age + ", dept=" + dept + ", grtSurname()=" + getSurname()
				+ ", getSal()=" + getSal() + ", toString()=" + super.toString() + "]";
	}
	
	
}

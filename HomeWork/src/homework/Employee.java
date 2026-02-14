package homework;

import java.util.Scanner;

public class Employee extends PersonEmp {
	String city;
	double salary;
	String dept;
	
	public Employee() {
		
	}
	
	public Employee(String name, int age, String city, double salary, String dept) {
		super(name, age);
		this.city = city;
		this.salary = salary;
		this.dept = dept;
	}
	void setcity(String city) {
		this.city=city;
		
	}
	String getcity() {
		return city;
	}
	
	void setsalary(double salary) {
		this.salary=salary;
	}
	
	double getsalary() {
		return salary;
	}
	
	void setdept(String dept) {
		this.dept=dept;
	}
	
	String getdept() {
		return dept;
	}
	
	void accept_property() {
		Scanner sc=new Scanner(System.in);
//		System.out.println("enter name");
//		name=sc.next();
//		System.out.println("enter age");
//		age=sc.nextInt();
		System.out.println("enter city");
		city=sc.next();
		System.out.println("enetr sal");
		salary=sc.nextDouble();
		System.out.println("enetr dept");
		dept=sc.next();

		super.show();
		
	}

	@Override
	public String toString() {
		return "Employee [city=" + city + ", salary=" + salary + ", dept=" + dept + ", name=" + name + ", age=" + age
				+ "]";
	}
	
	
	
	

}

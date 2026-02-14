package a;

import java.io.Serializable;

public class Employee implements Serializable {
	
	private String name;
	private int salary;
	
	public Employee() {
		
	}
	
	public Employee(String name,int salary) {
		this.name=name;
		this.salary=salary;
	}
	
	public String getName() {
		return name;
	}
	
	public int getSalary() {
		return salary;
	}

}

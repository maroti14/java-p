package filehandling;

import java.io.Serializable;

public class EmpS implements Serializable {
	private String name;
	private int salary;
	
	public EmpS() {
		
	}
	
	public EmpS(String name ,int salary) {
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

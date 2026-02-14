package filehandling;

import java.io.Serializable;

public class Employee implements Serializable {
	
	private String name;
	private int sal;
	
	public Employee() {
		
	}
	
	public Employee(String name,int sal) {
		this.name=name;
		this.sal=sal;
	}
	
	public void setName(String name) {
		this.name=name;
	}
	
	public String getName() {
		return name;
	}
	
	public void setSal(int sal) {
		this.sal=sal;
	}
	
	public int getSal() {
		return sal;
	}

}

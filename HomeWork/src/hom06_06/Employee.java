package hom06_06;

public class Employee {
	
	private String name;
	private double sal;
	
	public Employee() {
		
	}
	
	public Employee(String name , double sal) {
		this.name=name;
		this.sal=sal;
	}
	
	public void setName(String name) {
		this.name=name;
	}
	
	public String getName() {
		return name;
	}
	
	public void setSal(double sal) {
		this.sal=sal;
	}
	
	public double getSal() {
		return sal;
	}
	
	public String toString() {
		return "Employee [name= " + name +",  id= "+ sal+ "]";
	}
}

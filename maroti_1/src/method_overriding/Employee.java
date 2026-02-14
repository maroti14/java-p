package method_overriding;

public class Employee {
	double sal;
	String name;
	public Employee() {
		
	}
	public Employee(double sal, String name) {
		this.sal = sal;
		this.name = name;
	}
	
	double calculate_salary() {
		return sal;
	}
	
	
}

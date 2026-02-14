package encapsulation;

public class Student {
	private String name;
	private double salary;
	int age ;
	private int id;
	
	public void setName(String m) {
		name=m; 
	}
	
	public String getName() {
		return name;
	}
	public void setSalary(double n) {
		salary=n;
		
	}
	
	public double getSalary() {
		return salary;
	}
	
	public void age() {
		System.out.println(age);
	}
	

}

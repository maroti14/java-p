package hom06_06;

public class PersonEmployee extends Employee {
	
	
	String lname;
	public PersonEmployee() {
		
	}
	public PersonEmployee(String name, double sal, String lname) {
		super(name, sal);
		this.lname = lname;
	}
	
	public void setLname(String lname) {
		this.lname=lname;
	}
	
	public String grtlname() {
		return lname;
	}
	@Override
	public String toString() {
		return "PersonEmployee [lname=" + lname + ", getName()=" + getName() + ", getSal()=" + getSal() + "]";
	}
	
}

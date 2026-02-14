package method_overriding;

public class Programmer extends Employee {
	
	
	
	public Programmer(double sal, String name) {
		super(sal, name);
	}

	double calculate_salary() {
		return sal;
	}

}

package method_overriding;

public class Manager extends Employee{
	double bonus;
	public Manager(double sal, String name, double bonus) {
		super(sal, name);
		this.bonus = bonus;
	}
	
	double calculate_salary() {
		return sal;
	}
		
	}



package method_overriding;

public class Access_employee {
	public static void main(String[] args) {
		
	
	
	Employee m1=new Manager(120000, "maroti", 1500);
	System.out.println(m1.calculate_salary());
	
	Programmer p1=new Programmer(10000, "programmer");
	System.out.println(p1.calculate_salary());
	}

}

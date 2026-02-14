package array;

public class Employee_access {
	
	public static void main(String[] args) {
		Employee e1=new Employee();
//		e1.name="Maroti";
//		e1.salary=20000;
//		System.out.println("name-->"+e1.name);
//		System.out.println("salary-->"+e1.salary);
		
		Employee emp[]=new Employee[5];
		e1.accept_Value(emp);
		
		e1.sortsalary(emp);
		e1.show(emp);
		Double s;
		
	}

}

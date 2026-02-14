package inheritance;

public class Employee extends Member {
     String sirname;
	public Employee(String name, int age, int contact, String address, double salary,String s) {
		super(name, age, contact, address, salary);
		sirname=s;
	}
	
	void display() {
		System.out.println("name="+name);
		System.out.println("age"+age);
	}
	
	
	
}

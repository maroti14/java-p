package constructor_revision;

public class Employee {
	String name;
	String add;
	int id;
	int contact;
	
	public Employee() {
		
	}
	
	public Employee(String name,String add,int id,int contact) {
		
		this.name=name;
		this.add=add;
		this.id=id;
		this.contact=contact;
	}
	void show() {
		System.out.println(this.name);
		System.out.println(this.add);
		System.out.println(this.id);
		System.out.println(this.contact);
	}
}

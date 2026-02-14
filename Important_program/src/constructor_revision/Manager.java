package constructor_revision;

public class Manager extends Employee {
	String surname;
	String demp;
	public Manager() {
		
	}
	public Manager(String name, String add, int id, int contact, String surname, String demp) {
		super(name, add, id, contact);
		this.surname = surname;
		this.demp = demp;
		show();
	}
	
	void add() {
		System.out.println("surname-->"+this.surname);
		System.out.println("demp-->"+this.demp);
	}
	
}

package homework;

public class Rock extends Blocks {
	String city;
	double salary;
	public Rock() {

	}
	
	public Rock(String name,int contact,String city,double salary) {
		super(name,contact);
		this.city=city;
		this.salary=salary;
		System.out.println("city-->"+city);
		System.out.println("salary"+salary);
	}
	
	protected void Add1() {
		System.out.println("Hello Java");
	}

}

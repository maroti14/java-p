package practical;

public class Student extends Person {
	String name;
	int roll_no;
	public Student(String city, int contact, String name, int roll_no) {
		super(city, contact);
		this.name = name;
		this.roll_no = roll_no;
		
	}	
	
	public Student() {
		
	}
	void display(Student s) {
		System.out.println("name"+name);
		System.out.println("rolll-->"+roll_no);
		
	}

}

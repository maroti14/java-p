package this_super;

public class Person {
	String name;
	int age; 
	public Person() {
		
	}
	public Person(String name, int age) {
		super();
		this.name = name;
		this.age = age;
	} 
	void getinfo() {
		System.out.println(this.name);
		System.out.println(this.age);
	}

}

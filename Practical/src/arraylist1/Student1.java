package arraylist1;

public class Student1 {
	
	String name;
	int age;
	
	public Student1() {
		
	}
	
	public Student1(String name,int age) {
		this.name=name;
		this.age=age;
	}
	@Override
	public String toString() {
		return "[name--->"+name+"age---> "+age+"]";
	}

}

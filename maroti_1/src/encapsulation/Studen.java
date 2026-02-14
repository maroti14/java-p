package encapsulation;

public class Studen {
	public static void main(String[] args) {
		Student a1=new Student();
//		a1.name="Maroti";
		
		a1.setName("Maroti");
		System.out.println(a1.getName());
		
		a1.setSalary(100000);
		System.out.println(a1.getSalary());
		
		
		a1.age=19;
		a1.age();
		
	}

}

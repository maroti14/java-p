package homework;

public class Access_employee {
	public static void main(String[] args) {
		Employee a1=new Employee();
		a1.accept_property();
		System.out.println(a1);
		Employee a2=new Employee("maroti",19,"pcmc",100000,"id");
		System.out.println(a2);
		
	}

}

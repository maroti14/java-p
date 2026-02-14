package encapsulation;

public class School_s {
	public static void main(String[] args) {
		School_sg a1=new School_sg();
		
		a1.id=123;
		System.out.println(a1.id);
		
		a1.setname("maroti");
		a1.setroll_no(22);
		System.out.println(a1.getname());
		System.out.println(a1.getroll_no());
	}

}

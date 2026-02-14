package constructor_;

public class Constructor_get_set {
	public static void main(String[] args) {
		C_set_get a1=new C_set_get();
		a1.setName("Maroti");
		System.out.println(a1.getName());
		
		a1.setAge(18);
		System.out.println(a1.getAge());
		
		a1.setCountry("india");
		System.out.println(a1.getCountry());
		
	}

}

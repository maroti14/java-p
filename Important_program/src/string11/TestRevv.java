package string11;

public class TestRevv {
	
	void a1(String n) {
		System.out.println("normal==>"+n);
		
		StringBuilder s=new StringBuilder(n);
		System.out.println("String BBB  "+s);
		
		String p=s.reverse() .toString();
		System.out.println("Rev===> "+s);
		
		if(n.equals(p)) {
			System.out.println("palin");
		}else {
			System.out.println("not");
		}
		
	}

}

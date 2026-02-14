package autounboxing;

public class B {
	
	public static void main(String[] args) {
		String a="1225";
		
		Integer a1 =Integer.valueOf(a); //String convert Into Wrappr Class 
		int w=12;
		
		String aa=Integer.toString(w);
//		System.out.println(aa);
		Integer aa1= new Integer(1445);
		
		int e= aa1.intValue();
		System.out.println(e);
	}

}

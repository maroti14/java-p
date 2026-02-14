package autounboxing;

public class A {
	
	public static void main(String[] args) {
		String n="1234";
		
		int a=Integer.parseInt(n);  //String conver into primitive
		
		Integer a1 = Integer.valueOf(a); // primitive value convert Into Wraper Class
		
		String a2= a1.toString(); //Wraper Class convert Into String
		
	}

}

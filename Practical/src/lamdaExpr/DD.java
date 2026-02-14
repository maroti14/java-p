package lamdaExpr;

public class DD {
	
	public static void main(String[] args) {
		
		A a1= () -> System.out.println("mango");
		
		a1.m1();
		
		B b1=(a,b)-> a+b;
		int y=b1.add(44, 55);
		System.out.println(y);
		
		
		
	}

}

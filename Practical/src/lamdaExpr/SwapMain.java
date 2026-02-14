package lamdaExpr;

public class SwapMain {
	
	public static void main(String[] args) {
		
		Swapp s1=(a,b)->{
			int temp=a;
			 a=b;
			 b=temp;
			 System.out.println("a "+a);
			 System.out.println("b "+b);
		};
		s1.swap(120, 55);	
	}

}

package exception_12_06;

public class ArithmaticEx {
	public static void main(String[] args) {
		int a=12,b=2;
		try{
			System.out.println("----> "+a);
			System.out.println("----> "+b);
			int c=a/b;
			System.out.println("c===> "+c);
		}catch(ArithmeticException e) {
			System.out.println(e);
		}
	}
}

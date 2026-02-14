package exception;

public class Arithmatics {
	
	
	
	void add(int a,int b) {
		try {
			System.out.println("Start");
			int c=a/b;
			System.out.println(c);
		}catch(ArithmeticException e) {
			System.out.println(e);
			System.out.println("end");
		}
	}
	
	void Nullpoint() {
		System.out.println("Start");
		try {
			String n="maroti";
			int len=n.length();
			System.out.println(len);
		}catch(NullPointerException e){
			System.out.println(e);
			System.out.println("end");
		}
	}
	
	public static void main(String[] args) {
		
		Arithmatics a1=new Arithmatics();
//		a1.add(12, 0);
		a1.Nullpoint();
	}

}

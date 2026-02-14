package constructor_;

public class Constructor_c {
	Constructor_c(){
		System.out.println("hello Constructor");
	}
	private Constructor_c(int a) {
		a=10;
		System.out.println(a);
		
		
	}
	public static void main(String[] args) {
		Constructor_c b1=new Constructor_c();
//		b1.Constructor_c(4);
		
	}

}

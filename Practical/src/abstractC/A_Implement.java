package abstractC;

public class A_Implement implements A {

	@Override
	public void m1(int a,int b) {
		 int c=a+b;
		 System.out.println(c);
		
		
	}
	
	public static void main(String[] args) {
		A_Implement a1=new A_Implement();
		a1.m1(10, 10);
	}
	

}

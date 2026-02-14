package method_overloading;

public class Calculator {
	
	public int add(int a,int b) {
		int c=a+b;
		return c;
	}
	
	public double add(double a,double b) {
		double sum=a+b;
		return sum;
	}
	
	String add(String a,String b) {
		String name=a+b;
		return name;
		
	}

}

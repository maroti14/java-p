package lamdaExpr;

public class Test_Mul {
	
	public static void main(String[] args) {
		Mul a1=(a,b)->a*b;
		int y=a1.mul(12, 5);
		System.out.println(y);
	}

}

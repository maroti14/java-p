package factorial;

public class Factorial1 {
	public static void main(String[] args) {
		int b=7;
		int sum=1;
		int fact=1;
		for(int a=1;a<=b;a++) {
			fact=fact+a;
			System.out.println(fact);
		}
		System.out.println("total fact-->"+fact);
	}

}

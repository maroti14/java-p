package revision;

import java.util.Scanner;

public class Max {

	int a;
	int b;
	
	public void add() {
		Scanner sc=new Scanner(System.in);
		System.out.println("entre number ");
		a=sc.nextInt();
		b=sc.nextInt();
		if(a>b) {
			System.out.println("a is max ballance");
		}
		else if(b>a) {
			System.out.println("b is max number");
		}
	}
	public static void main(String[] args) {
		Max m1=new Max();
		m1.add();
	}

}

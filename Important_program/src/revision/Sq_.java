package revision;

import java.util.Scanner;

public class Sq_ {
	int a;
	int b;
	
	void add() {
		Scanner sc= new Scanner(System.in);
		System.out.println("enter no");
		a=sc.nextInt();
		b=a*a;
		System.out.println(b);
		
	}
	
	public static void main(String[] args) {
		Sq_ a1=new Sq_();
		a1.add();
	}

}

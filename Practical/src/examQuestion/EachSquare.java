package examQuestion;

import java.util.Scanner;

public class EachSquare {
	static int a;
	static int n;
	static int s;
	public static void add() {
		Scanner sc= new Scanner(System.in);
		System.out.println("enter no");
		a=sc.nextInt();
		while(a>0) {
			n=a%10;
			s=n*n;
			System.out.println(s);
			a=a/10;
		}
	}
	public static void main(String[] args) {
		EachSquare e1=new EachSquare();
		e1.add();
		
	}

}

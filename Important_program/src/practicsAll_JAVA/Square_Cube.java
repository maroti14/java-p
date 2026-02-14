package practicsAll_JAVA;

import java.util.Scanner;

public class Square_Cube {
	
	void Square() {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Number");
		int a=sc.nextInt();
		int b=a*a;
		System.out.println("square - > "+b);
	}
	void Cube() {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Number");
		int a=sc.nextInt();
		int b=a*a*a;
		System.out.println("Cube - > "+b);
	}
	public static void main(String[] args) {
		Square_Cube a1=new Square_Cube();
//		a1.Square();
		a1.Cube();
	}

}

package revision;

import java.util.Scanner;

public class Cube_ {
	
	int a;
	void add() {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter no");
		a=sc.nextInt();
		int b=a*a*a;
		System.out.println(b);
	}
	public static void main(String[] args) {
		Cube_ a1=new Cube_();
		a1.add();
	}

}

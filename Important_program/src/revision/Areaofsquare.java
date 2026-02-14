package revision;

import java.util.Scanner;

public class Areaofsquare {
	int a;
	void add() {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter no");
		a=sc.nextInt();
		int area=a*a;
		System.out.println("area"+area);
	}
	public static void main(String[] args) {
		Areaofsquare a1=new Areaofsquare();
		a1.add();
	}

}

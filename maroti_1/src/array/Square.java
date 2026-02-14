package array;

import java.util.Scanner;

public class Square {
	
	int a[]=new int[5];
	
	void add() {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter num");
		for(int i=0;i<a.length;i++) {
			a[i]=sc.nextInt();
		}
	}
	
	void showSquare() {
		for(int j=0;j<a.length;j++) {
			int b=a[j]*a[j];
			System.out.println(b);
		}
	}
	public static void main(String[] args) {
		Square s1=new Square();
		s1.add();
		s1.showSquare();
	}

}

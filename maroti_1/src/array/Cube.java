package array;

import java.util.Scanner;

public class Cube {
	int a[]=new int [5];
	
	void add() {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter no");
		for(int i=0;i<a.length;i++) {
			a[i]=sc.nextInt();
		}
	}
	
	void show() {
		for(int j=0;j<a.length;j++) {
			int b=a[j]*a[j]*a[j];
			System.out.println(b);
		}
	}
	public static void main(String[] args) {
		Cube c1=new Cube();
		c1.add();
		c1.show();
	}
}

package Practics;

import java.util.Scanner;

public class methods {
	public void sub() {
		int a,b;
		Scanner sc= new Scanner(System.in);
		System.out.println("enter no-> ");
		a=sc.nextInt();
		System.out.println("enter no-> ");
		b=sc.nextInt();
		int c=a-b;
		System.out.println("total sub-> "+c);
	}
	public void sum() {
		Scanner sc=new Scanner(System.in);
		int y,z;
		System.out.println("enter no-->");
		y=sc.nextInt();
		System.out.println("enter no--> ");
		z=sc.nextInt();
		int x=y+z;
		System.out.println("sum-->"+x);
	}
	public void mul() {
		Scanner sc=new Scanner(System.in);
		int m,t;
		System.out.println("enter no-->");
		m=sc.nextInt();
		System.out.println("enter no--> ");
		t=sc.nextInt();
		int n=m*t;
		System.out.println("mul-->"+n);
	}
	public void div() {
		Scanner sc=new Scanner(System.in);
		int f,g;
		System.out.println("enter no-->");
		f=sc.nextInt();
		System.out.println("enter no--> ");
		g=sc.nextInt();
		int h=f/g;
		System.out.println("div-->"+h);
	}
	

}

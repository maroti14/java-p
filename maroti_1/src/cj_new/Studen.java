package cj_new;

import java.util.Scanner;

public class Studen {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter name: ");
		st m2=new st();
		m2.name=sc.next();
		System.out.println("enter age");
		m2.age=sc.nextInt();
		System.out.println("enter Marks");
		m2.sub1=sc.nextInt();
		m2.sub2=sc.nextInt();
		m2.sub3=sc.nextInt();
		m2.sub4=sc.nextInt();
		m2.sub5=sc.nextInt();
		m2.total=m2.sub1+m2.sub2+m2.sub3+m2.sub4+m2.sub5;
		m2.per=m2.total*100/500;
		System.out.println(m2.total);
		System.out.println(m2.per);
	}
}

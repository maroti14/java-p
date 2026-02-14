package com.tka.string;

import java.util.Scanner;

public class Palindrom {
	
	String n ;
	String rev="";
//	char r='t';
	
	void accept() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Name");
		n= sc.next();
		for(int i=n.length()-1;i>=0;i--) {
			char a=n.charAt(i);
			rev=rev+a;
		}
		System.out.println(rev);
		if(n.equals(rev))
			System.out.println("Palindom");
		else
			System.out.println("Not Palindrom");
	}
	
	public static void main(String[] args) {
		Palindrom a = new Palindrom();
		a.accept();
	}

}

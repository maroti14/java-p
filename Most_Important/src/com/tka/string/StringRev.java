package com.tka.string;

import java.util.Scanner;

public class StringRev {
	
	String n;
	String rev="";
	
	
	public void revString() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Name");
		n=sc.next();
		for(int i=n.length()-1;i>=0;i--) {
			char a=n.charAt(i);
			rev=rev+a;
		}
		if(n.equals(rev))
			System.out.println("Palindrom");
		else
			System.out.println("Not");
	}
	
	public static void main(String[] args) {
		StringRev rev = new  StringRev();
		rev.revString();
	}

}

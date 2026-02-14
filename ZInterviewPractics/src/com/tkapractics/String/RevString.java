package com.tkapractics.String;

import java.util.Scanner;

public class RevString {
	
	String n;
	String rev="";
	
	public void revString() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Name");
		n=sc.next();
		for(int i=n.length()-1;i>=0;i--) {
			char ch=n.charAt(i);
			rev=rev+ch;
		}
		System.out.println(rev);
	}
	public static void main(String[] args) {
		RevString string = new RevString();
		string.revString();
	}

}

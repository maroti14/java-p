package com.string;

import java.util.Scanner;

public class RevString {
	
	String n;
	String rev=" ";
	
	void Rev() {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter name");
		n=sc.next();
		for(int i=n.length()-1;i>=0;i--) {
			char a=n.charAt(i);
			rev=rev+a;
		}
		System.out.println("Rev--> "+rev);
	}
	
	public static void main(String[] args) {
		RevString r=new RevString();
		r.Rev();
	}

}

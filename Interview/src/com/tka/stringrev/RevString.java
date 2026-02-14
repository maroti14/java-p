package com.tka.stringrev;

import java.util.Scanner;

public class RevString {
	
	String n;
	String rev="";
	
	
	public void revString() {
		Scanner sc =new Scanner(System.in);
		System.out.println("Enter String");
		n=sc.nextLine();
		for(int i=n.length()-1;i>=0;i--) {
			char a=n.charAt(i);
			
			rev=rev+a;
		}
		System.out.println(rev);
	}
	
	public static void main(String[] args) {
		RevString rev = new RevString();
		rev.revString();
	}

}

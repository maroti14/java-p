package com.string;

import java.util.Scanner;

public class PalindromString {
	
	String n;
	String rev="";
	
	public void Acceptvalue() {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter S");
		n=sc.next();
		for(int i=n.length()-1;i>=0;i--) {
			char ch=n.charAt(i);
			rev=rev+ch;
		}
		if(rev.equals(n)) {
			System.out.println("palindrom");
		}else {
			System.out.println("not");
		}
	}
	public static void main(String[] args) {
		PalindromString p1=new PalindromString();
		p1.Acceptvalue();
	}

}

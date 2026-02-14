package com.string;

import java.util.Scanner;

public class ReverseString {
	
	String n;
	String rev="";
	
	public void Accept() {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter n");
		n=sc.next();
		
		for(int i=n.length()-1;i>=0;i--) {
			char ch=n.charAt(i);
			rev=rev+ch;
		}
		System.out.println(rev);
	}
	public static void main(String[] args) {
		ReverseString r1=new ReverseString();
		r1.Accept();
	}

}

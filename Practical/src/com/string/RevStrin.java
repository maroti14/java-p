package com.string;

import java.util.Scanner;

public class RevStrin {
	String n;
	String rev="";
	
	public void Add() {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter name");
		n=sc.next();
		for(int i=n.length()-1;i>=0;i--) {
			char a1=n.charAt(i);
			rev=rev+a1;
		}
		if(rev.equals(n)) {
			System.out.println("palindrom");
		}
		else {
			System.out.println("not");
		}
	}	
		
	public static void main(String[] args) {
		RevStrin a1=new RevStrin();
		a1.Add();
	}
}

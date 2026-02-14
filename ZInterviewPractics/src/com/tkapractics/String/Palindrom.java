package com.tkapractics.String;

import java.util.Scanner;

public class Palindrom {
	
	String n;
	String rev="";
	
	public void checkPalindrom() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Name");
		n=sc.next();
		for(int i=n.length()-1;i>=0;i--) {
			char a=n.charAt(i);
			rev=rev+a;
		}
		if(rev.equals(n)) {
			System.out.println("Palindrom");
		}else {
			System.out.println("Not Palindrom");
		}
		
		
		
	}
	public void checkPali() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter String");
		n=sc.next();
		for(int i= n.length()-1;i>=0;i--) {
			char ch = n.charAt(i);
			rev=rev+ch;
		}
		
		if(rev.equals(n)) {
			System.out.println("Palindrom ");
		}else {
			System.out.println("Not");
		}
		
		
	}
	public static void main(String[] args) {
		Palindrom palindrom = new Palindrom();
//		palindrom.checkPalindrom();
		palindrom.checkPali();
	}
	

}

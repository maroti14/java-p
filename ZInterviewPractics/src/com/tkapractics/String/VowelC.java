package com.tkapractics.String;

import java.util.Scanner;

public class VowelC {
	
	int a;
	int len;
	String n;
	int count;
	
	
	public void countv () {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter String");
		n= sc.next();
		len=n.length();
		a=0;
		while(a<len) {
			char ch =n.charAt(a);
			a++;
			if(ch=='i'||ch=='a'||ch=='e'||ch=='o'||ch=='u') {
				count++;
			}
		}
		System.out.println("count = > "+count);
	}
	
	
	
	
	
	void cVowel() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter String");
		n=sc.next();
		
		int len=n.length();
		int a=0;
		while(a<len) {
			char ch =n.charAt(a);
			a++;
			if(ch=='e'||ch=='i' || ch=='o'||ch=='u'||ch=='a') {
				count++;
			}
		}
		System.out.println("Count Wovel => "+count);
	}
	
	public static void main(String[] args) {
		VowelC c = new VowelC();
		c.countv();
		c.cVowel();
	}

}

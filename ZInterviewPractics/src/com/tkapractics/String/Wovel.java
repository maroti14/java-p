package com.tkapractics.String;

import java.util.Scanner;

public class Wovel {
	
	int a;
	
	String n;
	int count;
	int len;
	
	public void CountWovel() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter N");
		n=sc.next();
		a=0;
		len=n.length();
		while(a<len) {
			char ch = n.charAt(a);
			a++;
			if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u') {
				count++;
			}
		}
		System.out.println("count = > "+count);
	}
	public static void main(String[] args) {
		Wovel wovel= new Wovel();
		wovel.CountWovel();
	}

}

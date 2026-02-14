package com.tkapractics.String;

import java.util.Scanner;

public class CountVowel {
	
	
	String n;
	int count;
	
	public void countvel() {
		
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter Wovel");
		n=sc.next();
		
		int len=n.length();
		int a=0;
		while(a<len) {
			char ch =n.charAt(a);
			a++;
			
			if(ch=='i'||ch=='a'||ch=='e'||ch=='o'||ch=='u') {
				count++;
			}
		}
	System.out.println(count);
		
	}
	
	public static void main(String[] args) {
		CountVowel vowel = new CountVowel();
		vowel.countvel();
	}

}

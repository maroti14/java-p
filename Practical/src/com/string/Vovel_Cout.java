package com.string;

import java.util.Scanner;

public class Vovel_Cout {
	
	String n;
	int count;
	void Vovel() {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter String ");
		n=sc.nextLine();
		int len= n.length();
		int i=0;
		while(i<len) {
			char ch=n.charAt(i);
			i++;
			if(ch=='a'|| ch=='e'||ch=='i'||ch=='o' || ch=='u') {
				count++;
			}
		}
		System.out.println("Count===> "+count);
	}
	public static void main(String[] args) {
		Vovel_Cout v=new Vovel_Cout();
		v.Vovel();
	}
}

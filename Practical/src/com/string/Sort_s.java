package com.string;

import java.util.Scanner;

public class Sort_s {
	
	String a;
	
	void add() {
		Scanner sc= new Scanner(System.in);
		System.out.println("enter no");
		a=sc.next();
	}
	void show(char b[]) {
		for(int i=0;i<b.length;i++) {
			System.out.println(b[i]);
		}
	}
	
	void sort() {
		char b[]=a.toCharArray();
		for(int i=0;i<b.length;i++) {
			for(int j=i+1;j<b.length;j++) {
				if(b[i]>b[j]) {
					char c=b[i];
					b[i]=b[j];
					b[j]=c;
				}
			}
		}
		show(b);
	}
	public static void main(String[] args) {
		Sort_s s1=new Sort_s();
		s1.add();
		s1.sort();
//		s1.show(null);
	}
}

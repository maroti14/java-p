package com.string;

import java.util.Scanner;

public class Sort_String {
	
	String s;
	
	void add() {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter s");
		s=sc.next();
	}
	void show(char a[]) {
		for(int j=0;j<a.length;j++) {
			System.out.println(a[j]);
		}
	}
	void sort() {
		char a[]=s.toCharArray();
		for(int i=0;i<a.length;i++) {
			for(int j=i+1;j<a.length;j++) {
				if(a[i]>a[j]) {
					char b=a[i];
					a[i]=a[j];
					a[j]=b;
				}
			}
		}
		show(a);
	}
	public static void main(String[] args) {
		Sort_String s1=new Sort_String();
		s1.add();
		s1.sort();
//		s1.show();
	}

}

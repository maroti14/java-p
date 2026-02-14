package com.tkapractics.String;

import java.util.Scanner;

public class SortString {
	
	String n;
	
	void addString() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter String");
		n=sc.next();
	}
	
	void show(char a[]) {
		for(int i=0;i<a.length;i++) {
			System.out.println(a[i]);
		}
		
	}
	
	void sort() {
		char a[]=n.toCharArray();
		for(int i=0;i<a.length;i++) {
			for(int j=i+1;j<a.length;j++) {
				if(a[i]>a[j]) {
					char temp=a[i];
					a[i]=a[j];
					a[j]=temp;
				}
			}
		}
		show(a);
	}
	
	public void swap() {
		int a=10;
		int b=5;
		
		a=a+b;
		b=a-b;
		a=a-b;
		
		System.out.println("a = > "+a);
		System.out.println("b = > "+b);
	}
	
	public static void main(String[] args) {
		SortString sortString = new SortString();
		sortString.addString();
		sortString.sort();
//		sortString.swap();
	}

}

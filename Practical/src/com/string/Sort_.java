package com.string;

import java.util.Scanner;

public class Sort_ {
//	String n []=new String[1];\
	String n;
	public void add() {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter String");
	
			n=sc.next();
		
	}
	
	public void show(char a[]) {
		for(int j=0;j<a.length;j++) {
			System.out.println(a[j]);
		}
	}
	
	public void sort() {
		char a[]=n.toCharArray();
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
		Sort_ s1=new Sort_();
		s1.add();
		s1.sort();
	}
}

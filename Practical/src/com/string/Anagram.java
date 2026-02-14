package com.string;

import java.util.Scanner;

public class Anagram {
	
	String s1;
	String s2;
	int count;
	
	void add() {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter st1");
		s1=sc.next();
		System.out.println("enter 2");
		s2=sc.next();		
		}
	
	char[] sort1(char a[]) {

		for(int i=0;i<a.length;i++) {
			for(int j=i+1;j<a.length;j++) {
				if(a[i]>a[j]) {
					char c=a[i];
					a[i]=a[j];
					a[j]=c;
				}
			}
		}
		return a;
	}
	
//	void sort2() {
//		char d[]=s2.toCharArray();
//		for(int i=0;i<d.length;i++) {
//			for(int j=i+1;j<d.length;j++) {
//				if(d[i]>d[j]) {
//					char e=d[i];
//					d[i]=d[j];
//					d[j]=e;
//				}
//			}
//		}
//	}
	void show() {
		char d[]=s1.toCharArray();
		char e[]=sort1(d);
		
		char f[]=s2.toCharArray();
		char s[]=sort1(f);
		if(e.length==s.length) {
			for(int i=0;i<f.length;i++) {
				for(int j=0;j<e.length;j++) {
					if(d[i]==e[j]) {
						count++;
						}
					
			}}
			if(count==s.length) {
				System.out.println("anogram");
			}else {
				System.out.println("bbb");
			}
		}
		
		show();
	}
	public static void main(String[] args) {
		Anagram a1=new Anagram();
		a1.add();
	
	}
}

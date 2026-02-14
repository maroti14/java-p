package com.string;

import java.util.Scanner;

public class Sorts {
	
	String s;
	
	public void Accpet() {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter String");
		s=sc.next();
	}
	public void show(char a[]) {
		for(int i=0;i<a.length;i++) {
			System.out.println(a[i]);
		}
	}
	
	public void sort() {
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
		Sorts s1=new Sorts();
		s1.Accpet();
		s1.sort();
	}

}

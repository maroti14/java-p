package com.string;

import java.util.Scanner;

public class SortString {
	
	String n;
	
	void Add() {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter String ");
		//for(int i=0;i<n.length();i++) {
			n=sc.next();
		}
	//}
	void Show(char a[]) {
		for(int j=0;j<a.length;j++) {
			System.out.println(a[j]);
		}
	}
	void Sort() {
		char a[]=n.toCharArray();
		for(int i=0;i<a.length;i++) {
			for(int j=i+1;j<a.length;j++) {
				if(a[i]>a[j]) {
					char c=a[i];
					a[i]=a[j];
					a[j]=c;
				}
			}
		}
		Show(a);
	}
	
	public static void main(String[] args) {
		SortString a1=new SortString();
		a1.Add();
		a1.Sort();
	}

}

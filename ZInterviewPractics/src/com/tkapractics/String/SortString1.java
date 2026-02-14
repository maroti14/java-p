package com.tkapractics.String;

import java.util.Iterator;
import java.util.Scanner;

public class SortString1 {
	
	String n;
	
	public void sortString() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Name");
		n=sc.next();
	}
	
	public void show(char a[]) {
		for (int i = 0; i < a.length; i++) {
			System.out.println(a[i]);
		}
	}
	
	public void sort() {
		char a[] =n.toCharArray();
		
		for (int i = 0; i < a.length; i++) {
			for (int j = i+1; j < a.length; j++) {
				if(a[i]>a[j]) {
					char temp=a[i];
					a[i]=a[j];
					a[j]=temp;
				}
			}
		}
		show(a);
		
	}
	
	public static void main(String[] args) {
		SortString1 sortString1 = new SortString1();
		sortString1.sortString();
		sortString1.sort();
		
	}

}

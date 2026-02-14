package com.mt.array;

import java.util.Scanner;

public class SortArrayy {
	
	
	int a[]= new int[5];
	
	
	public void acceptValue() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter A Number");
		for(int i=0;i<a.length;i++) {
			a[i]=sc.nextInt();
		}
	}
	
	
	void show() {
		for(int j=0;j<a.length;j++) {
			System.out.print(a[j]+", ");
		}
	}
	
	void sort() {
		for(int i=0;i<a.length;i++) {
			for(int j=i+1;j<a.length;j++) {
				if(a[i]<a[j]) {
					int temp = a[i];
					a[i]=a[j];
					a[j]=temp;
				}
			}
			
		}
		System.out.println("==="+a[0]);
	}
	
	
public static void main(String[] args) {
	
	SortArrayy arrayy = new SortArrayy();
	arrayy.acceptValue();
	arrayy.sort();
	arrayy.show();
	
}
}

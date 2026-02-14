package com.tkapractics.Array;

import java.util.Scanner;

public class SortArray {
	
	int a[]=new int [5];
	
	void acceptArray() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Num");
		for(int i=0;i<a.length;i++) {
			a[i]=sc.nextInt();
		}
	}
	
	public void Show() {
		for(int j=0;j<a.length;j++) {
			System.out.println(a[j]);
		}
	}
	
	public void sortArray() {
		for(int i=0;i<a.length;i++) {
			for(int j=i+1;j<a.length;j++) {
				if(a[i]<a[j]) {
					int temp=a[i];
					a[i]=a[j];
					a[j]=temp;
				}
			}
			
		}
//		System.out.println("first Small Array = > "+a[0]);
		System.out.println("Biggest Array = > "+a[0]);
	}
	
	public static void main(String[] args) {
		SortArray sortArray = new SortArray();
		sortArray.acceptArray();
		sortArray.sortArray();
		sortArray.Show();
	}

}

package com.mt.array;

import java.util.Scanner;

public class SumOddIndexElement {
	
	int []a= new int[4];
	
	int sum=0;
	
	void accept() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Number");
		for(int i=0;i<a.length;i++) {
			a[i]= sc.nextInt();
		}
	}
	
	void show() {
		for(int j=0;j<a.length;j++) {
			if(j%2!=0) {
				sum=sum+a[j];
			}
		}
		System.out.println("  sum : "+sum);
	}
	
	public static void main(String[] args) {
		SumOddIndexElement element = new SumOddIndexElement();
		element.accept();
		element.show();
		
	}

}

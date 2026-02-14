package com.mt.array;

import java.util.Scanner;

public class SumEvenElement {
	
	int [] a= new int[3];
	
	int sum =0;
	
	
	void acccept() {
		Scanner sc = new Scanner(System.in);
		System.out.println("ENter Number");
		for(int i=0;i<a.length;i++) {
			a[i]=sc.nextInt();
		}
	}
	
	void show() {
		for(int j=0;j<a.length;j++) {
			if(a[j]%2==0) {
		sum= sum+a[j];
			
			}
		
		}
		System.out.println(sum);
	}
	
	public static void main(String[] args) {
		SumEvenElement element = new SumEvenElement();
		element.acccept();
		element.show();
	}

}

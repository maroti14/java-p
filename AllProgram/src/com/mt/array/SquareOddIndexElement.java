package com.mt.array;

import java.util.Scanner;

public class SquareOddIndexElement {
	
	int a []= new int[6];
	
	void accept() {
		Scanner sc = new Scanner(System.in);
		System.out.println("ENter A Number");
		for(int i=0;i<a.length;i++) {
			a[i]= sc.nextInt();
		}
	}
	
	void show() {
		for(int j=0;j<a.length;j++) {
			if(j%2!=0) {
				
				int b= a[j]*a[j];
				System.out.println("Index : "+j+" : element : "+b);
			}
		}
	}
	
	public static void main(String[] args) {
		SquareOddIndexElement element = new SquareOddIndexElement();
		element.accept();
		element.show();
	}

}

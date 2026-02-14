package com.mt.array;

import java.util.Scanner;

public class OddIndexElement {
	
	int []a= new int[6];
	
	void accept() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Number");
		for(int i=0;i<a.length;i++) {
			a[i]=sc.nextInt();
		}
	}
	
	void show() {
		for(int j=0;j<a.length;j++) {
			if(j%2!=0) {
				System.out.println("index : "+j+" element : "+a[j]);
			}
		}
	}
	
	public static void main(String[] args) {
		OddIndexElement element = new OddIndexElement();
		element.accept();
		element.show();
	}

}

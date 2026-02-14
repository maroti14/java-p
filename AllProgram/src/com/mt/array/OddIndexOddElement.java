package com.mt.array;

import java.util.Scanner;

public class OddIndexOddElement {
	int [] a= new int[6];
	
	
	void accept() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Number");
		for(int i=0;i<a.length;i++) {
			a[i]=sc.nextInt();
		}
	}
	
	void show() {
		for(int j=0;j<a.length;j++) {
			if(j%2!=0 &&a[j]%2!=0) {
				System.out.println("Odd Index : "+j+" Odd Element : "+a[j]);
			}
		}
	}
	public static void main(String[] args) {
		OddIndexOddElement element = new OddIndexOddElement();
		element.accept();
		element.show();
	}
}

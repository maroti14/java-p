package com.mt.array;

import java.util.Scanner;

public class EventIndexEvenElement {
	
	int [] a= new int[6];
	
	
	void accept() {
		Scanner sc = new Scanner(System.in);
		System.out.println("ENter No");
		for(int i=0;i<a.length;i++) {
			a[i]=sc.nextInt();
		}
	}
	
	void show() {
		for(int j=0;j<a.length;j++) {
			if(j%2==0 && a[j]%2==0) {
				System.out.println("Even index : "+j+" Even Element : "+a[j]);
			}
		}
	}
	
	public static void main(String[] args) {
		EventIndexEvenElement element = new EventIndexEvenElement();
		element.accept();
		element.show();
	}

}

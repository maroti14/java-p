package com.tkapractics.Array;

import java.util.Scanner;

public class OddIndexSquare {
	
	int a[]= new int[6];
	
	public void accept() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter");
		for(int i=0;i<a.length;i++) {
			a[i]=sc.nextInt();
		}
	}
	
	public void show() {
		for(int j=0;j<a.length;j++) {
			if(a[j]%2!=0) {
				int b=j*j;
				System.out.println("index = > "+j+"  square of index = > "+b);
				
			}
		}
	}
	
	public static void main(String[] args) {
		OddIndexSquare square = new OddIndexSquare();
		square.accept();
		square.show();
	}

}

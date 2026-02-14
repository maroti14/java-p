package com.mt.array;

import java.util.Scanner;

public class EvenIndexCube {
	
	int a [] = new int[5];
	
	
	void acceptValue() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter A Number");
		
		for(int i=0;i<a.length;i++) {
			a[i]= sc.nextInt();
		}
	}
	
	void show() {
		for(int j=0;j<a.length;j++) {
			if(a[j]%2==0) {
				int b=j*j*j;
//				int b = a[j]*a[j]*a[j];
				System.out.print(b+" ");
			}
		}
	}
	public static void main(String[] args) {
		EvenIndexCube cube = new EvenIndexCube();
		cube.acceptValue();
		cube.show();
	}
	

}

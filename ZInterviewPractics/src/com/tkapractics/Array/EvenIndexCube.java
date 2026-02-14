package com.tkapractics.Array;

import java.util.Scanner;

public class EvenIndexCube {
	
	int a[]=new int[5];
	
	public void acceptA() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Number");
		for(int i=0;i<a.length;i++) {
			a[i]=sc.nextInt();
		}
	}
	
	public void showArray() {
		for(int j=0;j<a.length;j++) {
//			int b=a[j]*a[j]*a[j];
			if(a[j]%2==0) {
//				int b=a[j]*a[j]*a[j];
				int b=j*j*j;
				System.out.println("index = > "+j+"  cube = > "+b);
			}
				
			
		}
	}
	public static void main(String[] args) {
		EvenIndexCube cube = new EvenIndexCube();
		cube.acceptA();
		cube.showArray();
	}

}

package com.mt.array;

import java.util.Scanner;

public class CubeEvenIndexElement {
	
	int a[]= new int[6];
	
	void acceptValue() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter A Number");
		for (int i=0;i<a.length;i++) {
			a[i]= sc.nextInt();
		}
	}
	
	void show() {
		for(int j=0;j<a.length;j++) {
			if(j%2==0) {
				int b=a[j]*a[j]*a[j];
				System.out.println("index : "+j+":  element : "+b);
			}
		}
	}
	
	public static void main(String[] args) {
		CubeEvenIndexElement cubeEvenIndexElement = new CubeEvenIndexElement();
		cubeEvenIndexElement.acceptValue();
		cubeEvenIndexElement.show();
	}

}

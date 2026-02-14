package com.tkapractics.Array;

import java.util.Scanner;

public class EvenIndexElement {
	
	int a[]= new int [5];
	
	public void acceptA() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Array");
		for(int i=0;i<a.length;i++) {
			a[i]=sc.nextInt();
		}
		
	}
	
	public void showArray() {
		for(int j=0;j<a.length;j++) {
			
			if(a[j]%2==0)
				System.out.println(j);
			
		}
	}
	
	public static void main(String[] args) {
		EvenIndexElement element = new EvenIndexElement();
		element.acceptA();
		element.showArray();
	}
	

}

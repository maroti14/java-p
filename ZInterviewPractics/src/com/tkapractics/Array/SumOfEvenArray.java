package com.tkapractics.Array;

import java.util.Scanner;

public class SumOfEvenArray {
	
	int a[]= new int [5];
	int sum=0;
	
	public void accept() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Number");
		for(int i=0;i<a.length;i++) {
			a[i]=sc.nextInt();
		}
	}
	
	public void sumOfArrray() {
		for(int j=0;j<a.length;j++) {
			if(a[j]%2==0)
				sum=sum+a[j];
		}
		System.out.println("sum = > "+sum);
	}
	public static void main(String[] args) {
		SumOfEvenArray evenArray = new SumOfEvenArray();
		evenArray.accept();
		evenArray.sumOfArrray();
	}

}

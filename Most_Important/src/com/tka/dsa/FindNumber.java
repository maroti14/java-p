package com.tka.dsa;

import java.util.Scanner;

public class FindNumber {
	
	int a[]= new int [5];
	
	void Accept() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Number");
		for(int i=0;i<a.length;i++) {
			a[i]=sc.nextInt();
		}
	}
	
	void Show() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter X Number");
		int x= sc.nextInt();
		for(int j=0;j<a.length;j++) {
			if(a[j]==x) {
				System.out.println("found X - > "+j);
			}
		}
	}
	
	public static void main(String[] args) {
		FindNumber a = new FindNumber();
		a.Accept();
		a.Show();
	}

}

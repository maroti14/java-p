package com.mt.digit;

import java.util.Scanner;

public class CountDigit {
	
	int a;
	
	int n=0;
	int count =0;
	void countDigit () {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter A Number");
		a= sc .nextInt();
		while(a>0) {
			n=a%10;
			count++;
			a=a/10;
		}
		System.out.println("count => "+count);
		
	}
	
	
	
	
	public static void main(String[] args) {
		CountDigit countDigit = new CountDigit();
		countDigit.countDigit();
	}

}

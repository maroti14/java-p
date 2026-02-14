package com.tkapractics.digit;

import java.util.Scanner;

public class PrintDigit {
	
	int a;
	int n;
	int sum=0;
	
	public void digit() {
		while(a>0) {
			n=a%10;
			if(n%2==0)
			System.out.println(n);
			a=a/10;
		}
	}
	
	public void sumDigit() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter The Number");
		a=sc.nextInt();
		while(a>0) {
			n=a%10;
			sum=sum+n;
			a=a/10;
		}
		System.out.println("sum = > "+sum);
		
	}
	
	public void sumOfEvenNumber() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Number");
		a=sc.nextInt();
		while(a>0) {
			n=a%10;
			if(n%2==0)
				sum=sum+n;
			a=a/10;
		}
		System.out.println("sum Of Even Digit = >  "+sum);
	}
	
	public void sumOfOddDigit() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Number");
		a=sc.nextInt();
		while(a>0) {
			n=a%10;
			if(n%2!=0)
				sum=sum+n;
			a=a/10;
		}
		System.out.println("sum Of Odd Digit = > "+sum);
	}
	public void evenDigit() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Num");
		a=sc.nextInt();
		while(a>0) {
			n=a%10;
			if(n%2==0)
				System.out.println(n);
				a=a/10;
		}
//		System.out.println("Even Number = > "+n);
	}
	public static void main(String[] args) {
		PrintDigit digit = new PrintDigit();
//		digit.digit();
//		digit.sumDigit();
//		digit.sumOfEvenNumber();
//		digit.sumOfOddDigit();
		digit.evenDigit();
	}

}

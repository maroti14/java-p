package com.mt.digit;

import java.util.Scanner;

public class DigitAllProgram {
	
	
	int a;
	int n;
	int count=0;
	int sum =0;
	
	void evenDigit() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter A Number");
		a= sc.nextInt();
		while(a>0) {
			n=a%10;
			if(n%2==0)
				System.out.println("Event Digit => "+n);
			a=a/10;
		}
	}
	
	void oddDigit() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Number");
		a= sc.nextInt();
		while(a>0) {
			n=a%10;
			if(n%2!=0)
				System.out.println("Odd Number -> "+n);
			a=a/10;
		}
	}
	
	public void sumEventNumber() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Number");
		a=sc.nextInt();
		while(a>0) {
			n=a%10;
			if(n%2==0) 
				sum=sum+n;
			a=a/10;
		}
		System.out.println("Sum of Event Number = > "+sum);
	}
	
	void sumOddNumber() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Number");
		a= sc.nextInt();
		while(a>0) {
			n=a%10;
			if(n%2!=0)
			sum=sum+n;
			a=a/10;
		}
		System.out.println("Sum Odd Number => "+sum);
	}
	
	void allDigitSum() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter A Number");
		a=sc.nextInt();
		while(a>0) {
			n=a%10;
			sum=sum+n;
			a=a/10;
		}
		System.out.println("sum All Digit = > "+sum);
	}
	
	void countDigit() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter A Number");
		a=sc.nextInt();
		while(a>0) {
			int n =a %10;
			count++;
			System.out.println("count +"+count);
			a=a/10;
		}
		System.out.println(count);
	}
	
	public static void main(String[] args) {
		DigitAllProgram allProgram = new DigitAllProgram();
//		allProgram.evenDigit();
//		allProgram.oddDigit();
//		allProgram.sumEventNumber();
//		allProgram.sumOddNumber();
//		allProgram.allDigitSum();
		allProgram.countDigit();
	}
	

}

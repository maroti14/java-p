package com.mt.normal;

import java.util.Scanner;

public class RevNumber {
	
	
	int a;
	int rev;
	int n;
	int x;
	
	void rev () {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Number");
		a= sc.nextInt();
		x=a;
		
		while(a>0) {
			n=a%10;
			rev =  (rev*10)+n;
			a=a/10;
		}
//		System.out.println(rev==x?"Palindrom":"Not Palindrom");
		
		if(rev==x) {
			System.out.println("palindrom Number");
		}else {
			System.out.println("Not Palindrom Number");
		}
	}
	
	public static void main(String[] args) {
		RevNumber number = new RevNumber();
		number.rev();
	}

}

package com.tkapractics.Nomal;

import java.util.Scanner;

public class RevNo {
	
	int a;
	int rev;
	int n;
	int x;
	
	void revNum() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Number");
		a=sc.nextInt();
		x=a;
		while(a>0) {
			n=a%10;
			rev=(rev*10)+n;
			a=a/10;
		}
//		System.out.println(rev);
		
		if(rev==x)
			System.out.println("Palindrom");
		else
			System.out.println("Not");
	}
	public static void main(String[] args) {
		RevNo no = new RevNo();
		no.revNum();
	}

}

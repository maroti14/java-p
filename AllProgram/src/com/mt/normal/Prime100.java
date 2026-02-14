package com.mt.normal;

import java.util.Scanner;

public class Prime100 {
	
	static int i;
	static int j;
	
	public static void printPrime100() {
//		Scanner sc = new Scanner(System.in);
//		System.out.println("Enter Number");
//		i= sc.nextInt();
		for(i=1;i<=100;i++) {
			for(j=2;j<=i;j++) {
				if(i%j==0)
					break;
			}
			if(i==j) {
				System.out.println(i);
			}
		}
		
		
	}
	
	public static void main(String[] args) {
		Prime100.printPrime100();
	}
	
	

}

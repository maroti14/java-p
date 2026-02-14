package com.mt.normal;

import java.util.Scanner;

public class PrimeNumberCheck {
	
	static int  count =0;
	
	public static void checkPrime() {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter A Number");
		int b= scanner.nextInt();
		for(int i=1;i<=b;i++) {
			
			if(i%b==0);
			count++;
		}
		
		if(count==2) {
			System.out.println("Prime Number");
		}else {
			System.out.println("Not Prime Number");
		}
	}
	
	public static void main(String[] args) {
		PrimeNumberCheck.checkPrime();
	}

}

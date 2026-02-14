package com.practics;

import java.util.Scanner;

public class ArmStrong {
	
	public static void main(String[] args) {
		
//		Scanner scanner = new Scanner(System.in);
//		System.out.println("ENter a Numer");
//		int n = scanner.nextInt();
	
//		System.out.println(isArmStrongNumber(n));
		
		for(int i =100 ; i<=10000;i++) {
			if(isArmStrongNumber(i)) {
				System.out.print(i+"  ");
			}
		}
		
	}
	
	
	static boolean isArmStrongNumber(int n) {
		int original = n;
		int sum =0;
		while(n>0) {
			int rem = n%10;
			n=n/10;
			sum = sum + rem*rem*rem;
		}
		return sum == original;
	}

}

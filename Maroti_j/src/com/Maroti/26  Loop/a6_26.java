package com.Maroti;

import java.util.Scanner;

public class a6_26 {
	
	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.err.println("enter: ");
		
		int c=sc.nextInt();
		
		if(c%15==0 && c%3==0 || c%5==0 ) {
			System.out.println(c+" 3 and 5 or 15 are divisible");
		} else {
			System.out.println(c+" 3 and 5 divisible  or 15 are not divisible");
		}
	}

}

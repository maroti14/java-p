package com.Maroti;

import java.util.Scanner;

public class a2_29 {
	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("enter number: ");
		int a =sc.nextInt();
		int b =sc.nextInt();
		int c =sc.nextInt();
		
		if(a>b && a>c) {
			System.out.println("a is max no");
		}else if (b>a && b>c) {
			System.out.println("b is max no");
		}else {
			System.out.println("c is max no");
		}
	}

}

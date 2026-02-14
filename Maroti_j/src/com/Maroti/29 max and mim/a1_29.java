package com.Maroti;

import java.util.Scanner;

public class a1_29 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("enter num: ");
		int a =sc.nextInt();
		int b =sc.nextInt();
		int c =sc.nextInt();
		
		if(a>b && a>c) {
			System.out.println("a is minimum number"+a);
		}else if(b>c) {
			System.out.println("both are min num"+b);
		}else {
			System.out.println("c");
		}
		
	}

}

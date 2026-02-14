package com.Maroti;

import java.util.Scanner;

public class a5_26 {
	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		
//		System.out.println("enter no");
//		int b=sc.nextInt();
//		
//		if(b% 3==0&& b%5==0) {
//			System.out.println("divisible no ");
//		}else {
//			System.out.println("not divisible");
//		}
		
		int button = sc.nextInt();
		
		switch(button) {
		
		case 1:
			System.out.println("hello");
		break;
		case 2:
			System.out.println("hey");
		break;
		default:
			System.out.println("not erro");
		}
	}

}

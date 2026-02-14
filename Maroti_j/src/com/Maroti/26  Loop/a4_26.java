package com.Maroti;

import java.util.Scanner;

public class a4_26 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int a = sc.nextInt();
		
		if(a%7!=0) {
			System.out.println("divisible");
		}else {
			System.out.println("not");
		}
	}

}

package com.Maroti;

import java.util.Scanner;

public class a5_27 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		int b=sc.nextInt();
		
		if(a>b) {
			System.out.println("max no"+a);
		}else if(b>a) {
			System.out.println(" max no is b");
		}else {
			System.out.println("both are equal");
		}
	}

}

package com.Maroti;

import java.util.Scanner;

public class a6_27 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter min no: ");
		
		int a=sc.nextInt();
		int b=sc.nextInt();
		
		if(a>b) {
			System.out.println("min num "+ a);
		}else if(a<b){
			System.out.println("not min num b");
		}else {
			System.out.println("both are equal");
			
		}
	}

}

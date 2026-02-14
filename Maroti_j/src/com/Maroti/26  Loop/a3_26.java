package com.Maroti;
import java.util.Scanner;
public class a3_26 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter no: ");
		int a =sc.nextInt();
		
		if(a%3==0) {
			System.out.println("divisible");
		}else {
			System.out.println("not");
		}
	}

}

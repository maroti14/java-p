package com.tkapractics.Nomal;

import java.util.Scanner;

public class CheckPrime {
	
	int a;
	int b;
	int count=0;
	
	void checkPrime() {
		Scanner sc = new  Scanner(System.in);
		System.out.println("Enter Number");
		a=sc.nextInt();
		for(int i=1;i<=a;i++) {
			if(a%i==0)
				count++;
		}
		if(count==2)
			System.out.println("Prime No");
		else
			System.out.println("Not Prime");
	}
	
	public static void main(String[] args) {
		CheckPrime prime = new CheckPrime();
		prime.checkPrime();
	}

}

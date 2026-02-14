package com.tkapractics.Nomal;

import java.util.Scanner;

public class P {
	
	int a;
	int b;
	
	void prime100() {
		for(a=1;a<=100;a++) {
			for(b=2;b<=a;b++) {
				if(a%b==0)
					break;
			}
			if(a==b)
				System.out.println(a);
		}
	}
	
	public void checkPrime() {
		int count=0;
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter No");
		int a=sc.nextInt();
		for(int i=1;i<=a;i++) {
			if(a%i==0)
				count++;
		}
		
		if(count==2)
			System.out.println("prime");
		else
			System.out.println("Not");
	}
	
	public void reactanglePatter() {
		for(int r=5;r>=1;r--) {
			for(int c=1;c<=r;c++) {
				System.out.print("*");
			}
			System.out.println();
		}
		
	}
	
	public void a1 () {
		
		for(int r=1;r<=5;r++) {
			for(int c=r;c>=1;c--) {
				System.out.print("*");
			}
			System.out.println();
		}
	}
	
	
	
	
	public static void main(String[] args) {
		P p = new P();
//		p.prime100();
//		p.checkPrime();
//		p.reactanglePatter();
		p.a1();
	}

}

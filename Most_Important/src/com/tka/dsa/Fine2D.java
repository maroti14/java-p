package com.tka.dsa;

import java.util.Scanner;

public class Fine2D {
	
	int a[][]=new int [3][5];
	
	void Accept() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Number");
		for(int i=0;i<3;i++) {
			for(int j=0;j<5;j++) {
				a[i][j]=sc.nextInt();
			}
		}
	}
	
	void Show() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter X");
		int x = sc.nextInt();
		for (int i = 0; i < 3; i++) {
			for (int j = 0; j < 5; j++) {
				if(a[i][j]==x) {
					System.out.println("X found Locate - >  "+i+" "+j+"");
				}
				
			}
		}
	}
	
	public static void main(String[] args) {
		Fine2D a = new Fine2D();
		a.Accept();
		a.Show();
	}

}

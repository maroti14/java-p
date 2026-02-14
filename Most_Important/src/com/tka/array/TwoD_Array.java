package com.tka.array;

import java.util.Scanner;

public class TwoD_Array {
	
	int a [][]= new int[3][5];
	
	void acceptV() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Number");
		for(int i=0;i<3;i++) {
			for(int j=0;j<5;j++) {
				a[i][j]=sc.nextInt();
			}
		}
		display(a);
	}
	
	public void display(int [][] m) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter X Number");
		int x = sc.nextInt();
		for(int i=0;i<3;i++) {
			for(int j=0;j<5;j++) {
//				System.out.print(a[i][j]+" ");
				if(a[i][j]==x) {
					System.out.println("Found Location "+i+" , "+j);
				}
			}
//			System.out.println();
		}
		
	}
	
	public static void main(String[] args) {
		
		TwoD_Array a1 = new TwoD_Array();
		a1.acceptV();
	}

}

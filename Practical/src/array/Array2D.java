package array;

import java.util.Scanner;

public class Array2D {
	
	Scanner sc=new Scanner(System.in);
	
	int a[][]=new int [2][3];	 
	
	void Accept() {
//		Scanner sc=new Scanner(System.in);

		System.out.println("enter NAME");
		for(int i=0;i<2;i++) {
			for(int j=0;j<3;j++) {
				a[i][j]=sc.nextInt();
			}
		}
		display(a);
	}
	
	private void display(int [][]  ma) {
		for(int i=0;i<2;i++) {
			for(int j=0;j<3;j++) {
				System.out.println(a[i][j]+" ");
			}
			System.out.println();
		}
	}
	public static void main(String[] args) {
		Array2D a1=new Array2D();
		a1.Accept();
	}

}

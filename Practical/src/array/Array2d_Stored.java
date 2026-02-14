package array;

import java.util.Scanner;

public class Array2d_Stored {
	
	
	
	void Accept(int [][] ma) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Array first");
		for(int i=0;i<2;i++) {
			for(int j=0;j<2;j++) {
				ma[i][j]=sc.nextInt();
			}
		}
	
	}
	
	void Display(int [][] ma) {
		for(int i=0;i<2;i++) {
			for(int j=0;j<2;j++) {
				System.out.print(ma[i][j]+" ");
			}
			System.out.println();
		}
		
	
	}
	
	void adition(int a[][],int b[][],int c[][] ) {
	
		for(int x=0;x<a.length;x++){
			for(int y=0;y<a[x].length;y++) {
				c[x][y]=a[x][y]*b[x][y];
				
			}
			
		}
		
	}
	
	public static void main(String[] args) {
		Array2d_Stored a1=new Array2d_Stored();
		
		int a[][]=new int[2][2];
		int b[][]=new int[2][2];
		int c[][]=new int[2][2];
		a1.Accept(a);
		System.out.println("this is first matrix");
		a1.Display(a);
		a1.Accept(b);
		System.out.println("this is 2nd matrix");
		a1.Display(b);
		a1.adition(a, b, c);
		System.out.println("this is third matrix");
		a1.Display(c);
	}

}

package practice_04_05_2025;

import java.util.Scanner;

public class c {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter no: ");
		int y =sc.nextInt();
		int n=0;
		
		while(y>0) {
			n=y%10;
			n=n*n*n;
			System.out.println("y->"+y);
			System.out.println("n ->"+n);
			y=y/10;
		}
	}

}

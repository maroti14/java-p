package practice_04_05_2025;

import java.util.Scanner;

public class a {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter no: ");
		int y=sc.nextInt();
		while(y>0) {
			System.out.println("y "+y);
			int n=y%10;
			System.out.println("n "+ n);
			 y=y/10;
			
		}
	}

}

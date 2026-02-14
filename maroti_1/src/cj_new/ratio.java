package cj_new;

import java.util.Scanner;

public class ratio {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter no: ");
		int a=sc.nextInt();
		int b=sc.nextInt();
		
		double db=10*(a/b);
		
		System.out.println(db);
	}

}

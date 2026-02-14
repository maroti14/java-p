package practicsAll_JAVA;

import java.util.Scanner;

public class Min_Number {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("ENter Number");
		int a=sc.nextInt();
		int b=sc.nextInt();
		if(a<b) {
			System.out.println("A is Min number");
		}else if(b<a) {
			System.out.println("B Is Min Number");
		}
	}

}

package revision;

import java.util.Scanner;

public class Divisible_not_7 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter no");
		int a=sc.nextInt();
		if(a%7==0) {
			System.out.println("divisible");
		}
		else {
			System.out.println("not");
		}
	}

}

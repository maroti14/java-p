package revision;

import java.util.Scanner;

public class Divisible_3_5 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter no");
		
		int a=sc.nextInt();
		
		if(a%3==0&&a%7==0) {
			System.out.println("divisible by 3 and 7");
		}
		else {
			System.out.println("not");
		}
	}

}

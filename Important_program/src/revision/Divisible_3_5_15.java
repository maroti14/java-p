package revision;

import java.util.Scanner;

public class Divisible_3_5_15 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter no");
		int a=sc.nextInt();
		
		if(a%3==0&&a%5==0||a%15==0) {
			System.out.println("divisible by 3,5,15");
		}
		else {
			System.out.println("not");
		}
		
	}

}

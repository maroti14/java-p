package pract_control;

import java.util.Scanner;

public class Divisible_15_3_5 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		int a=sc.nextInt();
		if(a%3==0&&a%15==0||a%15==0) {
			System.out.println("divisible 3,5,15 "+ a);
		}else {
			System.out.println("not");
		}
		
	}

}

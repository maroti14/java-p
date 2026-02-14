package pract_control;

import java.util.Scanner;

public class Divisible_3_5 {
	public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	
	int a=sc.nextInt();
	
	if(a%3==0&&a%5==0) {
		System.out.println("divisible");
	}else {
		System.out.println("not");
	}
	}

}

package practicsAll_JAVA;

import java.util.Scanner;

public class DivisibleCheck {
	
	static void checkDivisible3() {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Number");
		 int a=sc.nextInt();
		if(a%3==0) 
			System.out.println("Divisible By  -->3  ");
		else 
			System.out.println("Not Divisible By 3");
	}
	
	static void checkDivisible7() {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Nummber");
		int a=sc.nextInt();
		if(a%7==0)
			System.out.println("Divisible By 7");
		else
			System.out.println("Not Divisible by 7");
	}
	
	static void checkDivisible3_5() {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Number");
		int a=sc.nextInt();
		if(a%3==0&&a%5==0)
			System.out.println("Divisible 3 And 5");
		else
			System.out.println("Not Divisible 3& 5");
	}
	
	static void checkDivisible3_5_15() {
		Scanner sc=new Scanner(System.in);
		System.out.println("ENter Number");
		int a=sc.nextInt();
		if(a%3==0&&a%5==0&&a%15==0)
			System.out.println("Divisible by 3 & 5 &  15");
		else
			System.out.println("Not Divisible by ");
	}
	
	public static void main(String[] args) {
//		DivisibleCheck.checkDivisible3();
//		DivisibleCheck.checkDivisible7();
//		DivisibleCheck.checkDivisible3_5();
		DivisibleCheck.checkDivisible3_5_15();
		
	}

}
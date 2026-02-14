package practicsAll_JAVA;

import java.util.Scanner;

public class Max_Number {
	
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Number");
		int a=sc.nextInt();
		int b=sc.nextInt();
		
		if(a>b) {
			System.out.println("A Is Max Number");
		}else {
			System.out.println("B Is Max Number");
		}
	}

}

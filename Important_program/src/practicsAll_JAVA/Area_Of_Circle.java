package practicsAll_JAVA;

import java.util.Scanner;

public class Area_Of_Circle {
	
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Number");
		int a=sc.nextInt();
		int circle=314/a*a;
		System.out.println("Circle - > "+circle);
	}

}

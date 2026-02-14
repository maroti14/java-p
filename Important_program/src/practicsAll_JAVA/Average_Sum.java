package practicsAll_JAVA;

import java.util.Scanner;

public class Average_Sum {
	
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Number");
		int a=sc.nextInt();
		int b=sc.nextInt();
		int c=sc.nextInt();
		int d=sc.nextInt();
		
		int total=a+b+c+d;
		
		double s=total/4;
		System.out.println("Average --> "+s);
	}

}

package practicsAll_JAVA;

import java.util.Scanner;

public class Reverce_Program {
	
	int a;
	int n=0;
	int rev=0;
	//int x=a;
	void RevNum() {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Number");
		a=sc.nextInt();
		int x=a;
		while(a>0) {
			n=a%10;
			rev=(rev*10)+n;
			a=a/10;
			
		}
		if(x==rev)
			System.out.println("Palindrom");
		else
			System.out.println("Not Palindrom");
		
		
	}
	public static void main(String[] args) {
		Reverce_Program a=new Reverce_Program();
		a.RevNum();
	}

}

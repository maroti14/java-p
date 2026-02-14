package inheritance;

import java.util.Scanner;

public class Palindrom {
	int rev=0;
	int n=0;
	int a =121;
	int x=a;
	
	public void add() {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter no");
		a=sc.nextInt();
		while(a>0) {
			n=a%10;
			rev=(rev*10)+n;
			a=a/10;
		}
		if(x==rev) {
			System.out.println("palindrom");
		}
		else {
			System.out.println("not");
		}
	}
}


package revision;

import java.util.Scanner;

public class Reverce_revision {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter no");
		int a=sc.nextInt();
		int n=0;
		int rev=0;
		while(a>0) {
			n=a%10;
			rev=(rev*10)+n;
			a=a/10;
		}
		System.out.println(rev);
	}

}

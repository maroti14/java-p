package reverce;

import java.util.Scanner;

public class Palindrom {
	int rev;
	int n;
	int a;
	int x=a;
	
	public void add() {
		Scanner sc= new Scanner(System.in);
		System.out.println("enter no");
		a=sc.nextInt();
		x=a;
		rev=0;
		n=0;
		while(a>0) {
			n=a%10;
			rev=(rev*10)+n;
			a=a/10;
		}
		System.out.println(rev);
		
		if(x==rev) {
			System.out.println("palindrom");
		}
		else {
			System.out.println("not");
		}
	}
	
	public static void main(String[] args) {
//		Palindrom a1=new Palindrom();
//		a1.add();
	}

}

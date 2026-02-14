package practicemock;

import java.util.Scanner;

public class Palindrom {
	int rev=0;
	int n=0;
	int b;
	int t=b;
	
	public Palindrom() {
		
	}
	
	public void aaa() {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter number");
		b=sc.nextInt();
		while(b>0) {
			n=b%10;
			rev=(rev*10)+n;
			b=b/10;
		}
		if(t==rev) {
			System.out.println("palindom");
		}
		else {
			System.out.println("not");
		}
	}

}

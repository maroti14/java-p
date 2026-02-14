package practicsAll_JAVA;

import java.util.Scanner;

public class Digit {
	int a;
	int b;
	int sum=0;
	int n;
	
	void evenNum() {
		for(int i=1;i<=100;i++) {
			if(i%2==0)
				System.out.println(i);
		}
	}
	
	void oddNum() {
		for(int i=1;i<=100;i++) {
			if(i%2!=0)
				System.out.println(i);
		}
	}
	
	void evenSum() {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Number");
		int i=sc.nextInt();
		while(i>0) {
			n=i%10;
			if(i%2==0)
				sum=sum+n;
			
			i=i/10;
		}
		System.out.println(sum);
	}
	
	public static void main(String[] args) {
		Digit a=new Digit();
//		a.evenNum();
//		a.oddNum();
		a.evenSum();
	}

}

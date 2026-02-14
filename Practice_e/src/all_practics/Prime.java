package all_practics;

import java.util.Scanner;

public class Prime {
	
	int b;
	int i;
	int j;
	int count=0;
	void Add() {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Number");
		b=sc.nextInt();
		
		for(int i=1;i<=b;i++) {
			if(b%i==0)
				count++;
		}
		if(count==2)
			System.out.println("Prime");
		else
			System.out.println("Not Prime");
	}
	
	void prime() {
		for(i=1;i<=100;i++) {
			for(j=2;j<=i;j++) {
				if(i%j==0)
					break;
			}
			
			if(i==j)
				System.out.println(i);
		}
	}
	
	public static void main(String[] args) {
		Prime p=new Prime();
//		p.Add();
		p.prime();
	}

}

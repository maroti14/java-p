package all_practics;

import java.util.Scanner;

public class Sqare_num_Even {
	
	int a;
	int n=0;
	
	void Add() {
		Scanner sc=new  Scanner(System.in);
		System.out.println("Enter number");
		a=sc.nextInt();
		while(a>0) {
			n=a%10;
			int b=n*n;
			if(a%2==0)
				
				System.out.println(b);
			a=a/10;
		}
	}
	public static void main(String[] args) {
		Sqare_num_Even a=new Sqare_num_Even();
		a.Add();
	}

}

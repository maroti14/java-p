package examQuetion;

import java.util.Scanner;

public class Array_Prime {
	
	int a[]=new int[5];
	

	
	void add() {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter number");
		for(int i=0;i<a.length;i++) {
			a[i]=sc.nextInt();
		}
	}
	boolean isprime(int n) {
//		int n;
		int count=0;
		for(int i=1;i<=n;i++) {
			if(n%i==0)
				count++;
		}
		if(count==2)
			return true;
		else
			return false;
		
		
		}
	void show() {
		for(int j=0;j<a.length;j++) {
			if(isprime(a[j])) 
			System.out.println(a[j]);
		}
	}
	public static void main(String[] args) {
		Array_Prime a1=new Array_Prime();
		a1.add();
		a1.show();
	}

}

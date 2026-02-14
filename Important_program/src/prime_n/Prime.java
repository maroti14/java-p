package prime_n;

import java.util.Scanner;

public class Prime {
	public void add() {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter no");
		int b=sc.nextInt();
		int count=0;
		for(int a=1;a<=b;a++) {
			if(b%a==0)
				count++;
		}
		if(count==2) {
			System.out.println("prime no");
		}
		else {
			System.out.println("not prime");
		}
	}

}

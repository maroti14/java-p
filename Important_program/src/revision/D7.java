package revision;

import java.util.Scanner;

public class D7 {
	int a;
	public void add() {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter no");
		a=sc.nextInt();
		
		if(a%7==0) {
			System.out.println("divisible by 7");
		}
		else {
			System.out.println("not");
		}
	}

}

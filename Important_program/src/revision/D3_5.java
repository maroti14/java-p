package revision;

import java.util.Scanner;

public class D3_5 {
	
	public void dd() {
		int a;
		Scanner sc=new Scanner(System.in);
		System.out.println("enter no");
		a=sc.nextInt();
		
		if(a%3==0&&a%5==0) {
			System.out.println("divisible 3 5");
		}
		else {
			System.out.println("not");
		}
		
	}

}

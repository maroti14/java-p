package methoDs;

import java.util.Scanner;

public class Max_ {
	int a,b;
	Scanner sc=new Scanner(System.in);
	
	public void dd() {
		System.out.println("enter a");
		a=sc.nextInt();
		System.out.println("en b");
		b=sc.nextInt();
		
		if(a>b) {
			System.out.println("max numbew"+a);
		}
		else {
			System.out.println("b is max no");
		}
	}

}

package prime_n;

import java.util.Scanner;

public class Prime1 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("emter");
		int b=sc.nextInt();
		int count=0;
		for(int a=1;a<=b;a++) {
			if(b%a==0)
				count++;
		}
		if(count==2) {
			System.out.println("prim");
		}
		else {
			System.out.println("not");
		}
	}

}

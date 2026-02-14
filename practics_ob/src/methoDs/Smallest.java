package methoDs;

import java.util.Scanner;

public class Smallest {
	public void smal() {
		Scanner sc =new Scanner(System.in);
		System.out.println("enter number");
		int n=sc.nextInt();
		int l=9;
		
		while(n>0) {
		int	d=n%10;
			if(d<l)
				l=d;
			n=n/10;
		}
		System.out.println(l);
	}
	
	public void big() {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter no");
		int m=sc.nextInt();
		int a=0;
//		int a;
		while(m>0) {
		int	d=m%10;
			if(d>a)
				a=d;
			m=m/10;
		}
		System.out.println(a);
	}
	

}

package reverce;

import java.util.Scanner;

public class Absolute_difference {
	
	int rev;
	int y;
	int n=0;
	int absolute;
	
	public void revv() {
		Scanner sc= new Scanner(System.in);
		System.out.println("enter no");
		y=sc.nextInt();
		while(y>0) {
			n=y%10;
			rev=(rev*10)+n;
			y=y/10;
			
			absolute= y-rev;
		}
		System.out.println("rev "+rev);
		System.out.println("absolute "+absolute);
	}
	public static void main(String[] args) {
		Absolute_difference r1=new Absolute_difference();
		r1.revv();
	}

}

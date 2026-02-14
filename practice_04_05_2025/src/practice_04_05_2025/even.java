package practice_04_05_2025;

import java.util.Scanner;

public class even {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter no: ");
		int y =sc.nextInt();
		int n=0;
		while(y>=50) {
			n=y%10;
			if(n%2==0)
			System.out.println("n: "+n);
			y=y/10;
			
			
		}
	
	}

}

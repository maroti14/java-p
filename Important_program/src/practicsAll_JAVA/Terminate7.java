package practicsAll_JAVA;

import java.util.Scanner;

public class Terminate7 {
	
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int b=0;
		while(b>=0) {
			System.out.println("Enter Number");
			int n=sc.nextInt();
			if(n==7)
				break;
			b++;
		}
		System.out.println("End program");
		
	}

}

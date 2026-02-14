package practicemock;

import java.util.Scanner;

public class Infinite {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
//		System.out.println("enter no");
		
//		int a=sc.nextInt();
		
		int a=0;
		while(a>=0) {
			System.out.println("enter no");
			int n=sc.nextInt();
			if(n==7)
				break;
			a++;
		}
		
	}

}

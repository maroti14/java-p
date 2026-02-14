package wed_08_05_2024;

import java.util.Scanner;

public class odd_cube {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter no: ");
		int a=sc.nextInt();
		int n=0;
		while(a>0) {
			n=a%10;
			int b=n*n*n;
			if(a%2!=0)
			System.out.println(b);
			a=a/10;
		}
		
	}

}

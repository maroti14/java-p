package wed_08_05_2024;

import java.util.Scanner;

public class b {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter no: ");
		int a=sc.nextInt();
		int n=0;
		int rev=0;
		while(a>0) {
			n=a%10;
			rev=(rev*10)+n;
			a=a/10;
			System.out.println(rev);
		}
	}

}

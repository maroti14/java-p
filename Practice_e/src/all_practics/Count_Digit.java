package all_practics;

import java.util.Scanner;

public class Count_Digit {
	
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Number");
		int n=0;
		int count=0;
		int a=sc.nextInt();
		while(a>0) {
			n=a%10;
			count++;
			a=a/10;
		}
		System.out.println("Count - > "+count);
	}

}

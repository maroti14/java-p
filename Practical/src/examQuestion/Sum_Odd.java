package examQuestion;

import java.util.Scanner;

public class Sum_Odd {
	
	static int a;
	static int n;
	static int sum;
	
	public static void add() {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter num");
		a=sc.nextInt();
		while(a>0) {
			n=a%10;
			sum=n+n;
			if(a%2!=0)
			System.out.println(sum);
			a=a/10;
		}
	}
	
	public static void main(String[] args) {
		Sum_Odd.add();
	}

}

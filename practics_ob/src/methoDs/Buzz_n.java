package methoDs;

import java.util.Scanner;


public class Buzz_n {
	public static void main(String[] args) {
		Buzz a1=new Buzz();
		Scanner sc=new Scanner(System.in);
		
		System.out.println("enter no");
		a1.a=sc.nextInt();
		a1.b=sc.nextInt();
		while(a1.a<=a1.b) {
			
			
		}
		if(a1.a%7==0&&a1.b%7==0) {
			System.out.println("buzz no");
		}
		else {
			System.out.println("not");
		}
	}

}

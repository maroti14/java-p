package palindrom;

import java.util.Scanner;

public class Bingo {
	
	public static void main(String[] args) {
		
		Scanner sc= new Scanner(System.in);
		System.out.println("enter no");
		int a=sc.nextInt();
		if(a%7==0) 
			System.out.println(a);
		int b=a%10;
		if(a%7==0&&a%10==7) {
			System.out.println("bingo nuumber");
		}else {
			System.out.println("not");
		}
		
	}
}

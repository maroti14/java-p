package loop;

import java.util.Scanner;

public class b {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter no");
		
		int a =sc.nextInt();
		
		
		if(a%3==0 && a%5==0) {
			System.out.println("mango and apple");
		}else if(a%5==0) {
			System.out.println("apple");
		}else if(a%3==0) {
			System.out.println("mango");
		}
	}

}

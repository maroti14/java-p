package revision;

import java.util.Scanner;

public class D {
	public static void main(String[] args) {
		
//		int a= 500;
//		
//		while(a>=300) {		
//			if(a==255)
//				break;
//			System.out.println(a);
//			a--;
//			
//			
////		}
//		
//		int a=10;
//		do {
//			if(a%3==0)
//			System.out.println(a);
//			a++;
//		}while(a<=60);
		
//		Scanner sc=new Scanner(System.in);
//		System.out.println("enter no");
//		int a=sc.nextInt();
//		while(a<=10) {
//			a++;
//			if(a==7)
//				System.out.println(a);
		
		Scanner sc=new Scanner(System.in);
		System.out.println("enter");
		int b=sc.nextInt();
		if(b%3==0&&b%5==0) {
			System.out.println("mango and apple");
		}
		else if(b%3==0) {
			System.out.println("Mango");
		}
		else {
			System.out.println("apple");
		}
		}
	}



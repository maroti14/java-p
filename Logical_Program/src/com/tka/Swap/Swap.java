package com.tka.Swap;

public class Swap {
	
	public static void main(String[] args) {
		int a=10;
		int b=78;
		
		a=a+b;
		b=a-b;
		a=a-b;
		
		System.out.println("A - > "+a+" B - > "+b);
	}

}

package com.tka.java1_8;

public class Func implements A,B {

	@Override
	public void m1() {
		// TODO Auto-generated method stub
		
	}
	@Override
	public int Add(int a, int b) {
		// TODO Auto-generated method stub
		return 0;
	}
	
	
	
	public static void main(String[] args) {
		A a1 =() ->
				System.out.println("hello");
		a1.m1();
		
		B b1 =(a,b) -> a+b;
		int y =b1.Add(15, 10);
		System.out.println(y);
	}



	

	
	
	

}

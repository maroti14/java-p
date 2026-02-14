package com.poly;

public class OverLoad {

	
	
	public int sum(int a, int b) {

		return a + b;		
	}

	public double sum(double a, double b, double c) {

		System.out.println("Car is Stating ");
		return a + b + c;

	}

	public String sum(String name) {

		System.out.println("car is stoped");

		return name;

	}

}

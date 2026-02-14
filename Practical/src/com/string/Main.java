package com.string;

public class Main {
	void m1(String n) {
		System.out.println("normal String==>"+n);
		
		StringBuilder s=new StringBuilder(n);
		System.out.println("String builder==> "+s);
		
		String a=s.reverse().toString();
		System.out.println(a);
		if(n.equals(a)) {
			System.out.println("pal");
		}else {
			System.out.println("not");
		}
		
	}
	

}

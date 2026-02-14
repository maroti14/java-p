package com.string;

import java.util.Scanner;

public class CountVovel {
	
//	String name="hello how are tou java proggraming language";
	int count;
	String n;
	
	public void counVo() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Name");
		n=sc.next();
		for (int i = 0; i < n.length(); i++) {
			char a= n.charAt(i);
			if(a=='a' || a=='e'||a=='i'||a=='o'||a=='u') {
				count++;
			}
			
			
		}
		System.out.println("count - > "+count);
		
	}
	
	public static void main(String[] args) {
		CountVovel c = new CountVovel();
		c.counVo();
	}

}

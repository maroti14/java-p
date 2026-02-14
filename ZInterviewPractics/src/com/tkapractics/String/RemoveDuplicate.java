package com.tkapractics.String;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class RemoveDuplicate {
	
	String n;
	
	
	public void remo() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Name");
		n= sc.next();
		StringBuilder b= new StringBuilder();
		
		Set<Character> set = new HashSet<Character>();
		for(int i=0;i<n.length();i++) {
			set.add(n.charAt(i));
		}
		for (Character character : set) {
			b.append(character);
		}
		System.out.println(b);
	}
	
	public static void main(String[] args) {
		RemoveDuplicate duplicate = new RemoveDuplicate();
		duplicate.remo();
	}

}

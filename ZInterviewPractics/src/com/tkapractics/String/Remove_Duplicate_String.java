package com.tkapractics.String;

import java.util.HashSet;
import java.util.Set;

public class Remove_Duplicate_String {
	
	String str="Programming";
	
	public void removeDuplicate() {
		
		StringBuilder b = new StringBuilder();
		
		str.chars().distinct().forEach(s -> b.append((char)s));
		System.out.println(b);
		
	}
	
	public void removeDuplicate2() {
		StringBuilder b = new StringBuilder();
		for(int i=0;i<str.length();i++) {
			char ch = str.charAt(i);
			int intx= str.indexOf(ch,i+1);
			if(intx == -1) {
				b.append(b);
			}
		}
		System.out.println(b);
	}
	
	public void removeDuplicate3() {
		StringBuilder b = new StringBuilder();
		Set<Character> set = new HashSet<Character>();
		for(int i=0;i<str.length();i++) {
			set.add(str.charAt(i));
		}
		for(Character c:set) {
			b.append(c);
		}
		System.out.println(b);
	}
	
	public static void main(String[] args) {
		Remove_Duplicate_String duplicate_String = new Remove_Duplicate_String();
//		duplicate_String.removeDuplicate();
//		duplicate_String.removeDuplicate2();
		duplicate_String.removeDuplicate3();
		
	}

}

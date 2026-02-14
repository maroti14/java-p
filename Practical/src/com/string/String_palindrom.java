package com.string;

public class String_palindrom {
	
private boolean ma;

//	String n;
//	String rev="";
	
	boolean add(String n,String rev) {
		for(int i=n.length()-1;i>=0;i--) {
			char ch=n.charAt(i);
			rev=rev+ch;
		}
		if(n.equals(rev))
			return true;
		else
			return false;
	}
	
	public static void main(String[] args) {
		String_palindrom s1=new String_palindrom();
		s1.add("maroti", "");
		
		s1.ma=s1.add("lal", "");
		System.out.println(s1.ma);
	}

}

package reverce;

import java.util.Scanner;

public class String_Palindrom {
	
	String n;
	String rev="";
	
	boolean cheeckPalindrom() {
		Scanner sc=new  Scanner(System.in);
		System.out.println("Enter String");
		n=sc.next();
		for(int i=n.length()-1;i>=0;i--) {
			char a=n.charAt(i);
			rev=rev+a;
		}
		if(n.equals(rev))
			return true;
		else
			return false;
	}
	public static void main(String[] args) {
		String_Palindrom a=new String_Palindrom();
//		a.cheeckPalindrom();
		
		boolean aa=a.cheeckPalindrom();
		System.out.println("----> "+aa);
	}

}

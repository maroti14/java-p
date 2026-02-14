package string11;

import java.util.Scanner;

public class ReverceString {
	
	String n="hello";
	String rev=" ";
	
	void rev() {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter String");
		n=sc.next();
		for(int i=n.length()-1;i>=0;i--) {
			char a=n.charAt(i);
			rev=rev+a;
		}
		System.out.println(rev);
	}
	
	
	public static void main(String[] args) {
		ReverceString r1=new ReverceString();
//		r1.rev();
		
		String a="hello";
		StringBuilder ss=new StringBuilder(a);
		ss.reverse();
		System.out.println(ss);
	}

}

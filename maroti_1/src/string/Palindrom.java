package string;

import java.util.Scanner;

public class Palindrom {
	
	String a;
	String rev="";
	
	void checkPalindrom() {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter String");
		a=sc.next();
		for(int i=a.length()-1;i>=0;i--) {
			char ch=a.charAt(i);
			rev=rev+ch;
		}
		if(rev.equals(a)) {
			System.out.println("palindrom");
		}else {
			System.out.println("Not");
		}
	}
	public static void main(String[] args) {
		Palindrom p1=new Palindrom();
		
		p1.checkPalindrom();
	}

}

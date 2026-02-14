package reverce;

import java.util.Scanner;

public class Reverce_String {
	
	String n;
	String rev="";
	
	void Rev() {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter String");
		n=sc.next();
		for(int i=n.length()-1;i>=0;i--) {
			char a=n.charAt(i);
			rev=rev+a;
		}
		if(n.equals(rev))
			System.out.println("Palindrom");
		else
			System.out.println("Not Palindrom");
	}
	public static void main(String[] args) {
		Reverce_String a=new Reverce_String();
		a.Rev();
	}

}

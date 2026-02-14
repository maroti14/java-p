package examQuetion;

import java.util.Scanner;

public class String_palindrom {
	
	String n;
	String rev="";
	
	void add() {
		Scanner sc=new Scanner(System.in);
		System.out.println("entrer name");
		n=sc.next();
		for(int i=n.length()-1;i>=0;i--) {
			char ch=n.charAt(i);
			rev=rev+ch;
		}
		if(rev.equals(n)) {
			System.out.println("pali");
		}else {
			System.out.println("not");
		}
	}
	public static void main(String[] args) {
		String_palindrom s1=new String_palindrom();
		
		s1.add();
	}

}

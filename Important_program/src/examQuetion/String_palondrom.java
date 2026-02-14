package examQuetion;

import java.util.Scanner;

public class String_palondrom {
	
	static String n;
	static String rev="";
	
	public static void add() {
		Scanner sc= new Scanner(System.in);
		System.out.println("enter name");
		n=sc.next();
		for(int i=n.length()-1;i>=0;i--) {
			char ch=n.charAt(i);
			rev=rev+ch;
		}
		if(n.equals(rev))
			System.out.println("palindrom");
		else
			System.out.println("not palindton");
	}
	
	public static void main(String[] args) {
//		String_palindrom s1=new String_palindrom();
		String_palondrom.add();
	}

}

package all_practics;

import java.util.Scanner;

public class String_Rev {
	
	String n;
	String rev=" ";
	
	void Rev() {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a String");
		n=sc.next();
		for(int i=n.length()-1;i>=0;i--) {
			char a=n.charAt(i);
			rev=rev+a;
		}
		System.out.println("Rev - - > "+rev);
		if(n.equals(rev))
			System.out.println("Palindrom");
		else
			System.out.println("Not");
			
	}
	
	public static void main(String[] args) {
		String_Rev a1=new String_Rev();
		a1.Rev();
	}

}

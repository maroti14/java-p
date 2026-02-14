package practics;

import java.util.Scanner;

public class CheckPalindrom {
	
	String name;;
	String rev="" ;
	
	
	 void  checkPalindeom() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Name");
		name = sc.next();
		for(int i = name.length()-1 ;i>=0;i--) {
			char ch = name.charAt(i);
			rev = rev +ch;
			
		
		}
		if(name.equals(rev))
			System.out.println("Palindrom");
		else
			System.out.println("not");
	}
	
	public static void main(String[] args) {
		CheckPalindrom checkPalindrom = new CheckPalindrom();
		checkPalindrom.checkPalindeom();
	}

}

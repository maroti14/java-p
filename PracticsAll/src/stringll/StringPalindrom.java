package stringll;

import java.util.Scanner;

public class StringPalindrom {
	
	String rev ="";
	String name;
	
	boolean checkStringPalindrom() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter A number");
		name = sc.nextLine();
		for(int i =name.length()-1;i>=0;i--) {
			char ch = name.charAt(i);
			rev = rev +ch;
		}
		if(name.equals(rev)) {
			return true;
		}else {
			return false;
		}
	}
	
	public static void main(String[] args) {
		StringPalindrom palindrom = new StringPalindrom();
		boolean n = palindrom.checkStringPalindrom();
		System.out.println("check : "+n);
	}
	
	

}

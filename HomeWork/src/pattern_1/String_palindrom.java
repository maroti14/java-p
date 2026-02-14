package pattern_1;

import java.util.Scanner;

public class String_palindrom {
	
	 String n;
	 String rev="";
	
	public void checkPalindrom() {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter String");
		n=sc.next();
		
		for(int i=n.length()-1;i>=0;i--) {
			char ch=n.charAt(i);
			rev=rev+ch;
			
		}
//		System.out.println(rev);
		
		if(n.equals(rev)) {
			System.out.println("palindrom String");
		}else {
			System.out.println("not Palundrom");
		}
	}
	
	public static void main(String[] args) {
		String_palindrom s1=new String_palindrom();
		s1.checkPalindrom();
	}

}

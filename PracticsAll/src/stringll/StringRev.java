package stringll;

import java.util.Scanner;

public class StringRev {
	
	String rev="";
	String n;
	
	void rev() {
		Scanner sc = new Scanner(System.in);
		System.out.println("ENter a Number");
		n= sc.next();
		for(int i=n.length()-1;i>=0;i--) {
			char ch = n.charAt(i);
			rev = rev+ch;
		}
		System.out.println("Rev String : "+rev);
	}
	
	public static void main(String[] args) {
		StringRev rev = new StringRev();
		rev.rev();

	}
	

}

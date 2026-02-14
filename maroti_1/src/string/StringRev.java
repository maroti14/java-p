package string;

import java.util.Scanner;

public class StringRev {
	String name;
	String rev="";
	
	void sr() {
		Scanner sc= new Scanner(System.in);
		System.out.println("enter name");
		name=sc.next();
		
		for(int i=name.length()-1;i>=0;i--) {
			char len=name.charAt(i);
			rev=rev+len;
			
		}
		if(name.equals(rev)) {
			System.out.println("palindrom");
		}else {
			System.out.println("not");
		}
	}
	public static void main(String[] args) {
		StringRev s1=new StringRev();
		s1.sr();
	}
	
}

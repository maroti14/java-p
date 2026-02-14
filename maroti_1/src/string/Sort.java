package string;

import java.util.Scanner;

public class Sort {
	
	String n;
	String rev="";
	
	void add() {
		Scanner sc= new Scanner(System.in);
		n=sc.next();
		for(int i=n.length()-1;i>=0;i--) {
			
			char ch=n.charAt(i);
			rev=rev+ch;
			
		}
		if(n.equals(rev)) {
			System.out.println("pali");
		}else {
			System.out.println("not");
		}
	}
	public static void main(String[] args) {
		Sort s1=new Sort();
		s1.add();
	}

}

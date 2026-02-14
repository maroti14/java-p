package all_practics;

import java.util.Scanner;

public class StringRev {
	
	String n;
	String rev="";
	
	void StringRev() {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter String");
		n=sc.next();
		for(int i=n.length()-1;i>=0;i--) {
			char a=n.charAt(i);
			rev=rev+a;
		}
		if(rev.equals(n))
			System.out.println("Palindrom");
		else
			System.out.println("Not palindrom");
	}
	
	public static void main(String[] args) {
		StringRev a1 = new StringRev();
		a1.StringRev();
	}

}

package all_practics;

import java.util.Scanner;

public class Revs {
	
	String n;
	String Rev="";
	
	void CheckRev() {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter String");
		n=sc.next();
		for(int i=n.length()-1;i>=0;i--) {
			char a = n.charAt(i);
			Rev=Rev+a;
		}
		if(n.equals(Rev))
			System.out.println("Palindrom");
		else
			System.out.println("NOt Palindrom");
	}
	public static void main(String[] args) {
		Revs a1 =new Revs();
//		a1.CheckRev();
		
		
		String name ="Maroti";
		StringBuffer a2 = new StringBuffer(name);
		a2.reverse();
		System.out.println(a2);
	}

}

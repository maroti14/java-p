package string;

import java.util.Scanner;

public class ReverceString {
	
	String name;
	String reverce=" ";
	int n;
	public void rev() {
		Scanner sc =new Scanner(System.in);
		System.out.println("enter  name");
		name=sc.next();
		String reverce=" ";
		int len=name.length(); 
		for(int a=name.length()-1;a>=0;a--)	{
			reverce=reverce+name.charAt(a);	
		}
		
		
	}
	public static void main(String[] args) {
		ReverceString r1=new ReverceString();
		r1.rev();
	}

}

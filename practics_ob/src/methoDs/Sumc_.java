package methoDs;

import java.util.Scanner;

public class Sumc_ {
	public static void main(String[] args) {
		
		Sumc s1=new Sumc();
//		s1.ss();
		
		Scanner sc=new Scanner(System.in);
		System.out.println("enter no");
		
		s1.a=sc.nextInt();
		System.out.println("e");
		s1.b=sc.nextInt();
		System.out.println("ee");
		s1.c=sc.nextInt();
		
		s1.total=s1.a+s1.b+s1.c;
		
		System.out.println(s1.total);

		
		
	}

}

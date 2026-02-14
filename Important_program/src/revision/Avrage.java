package revision;

import java.util.Scanner;

public class Avrage {
	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("enter number");
		int a=sc.nextInt();
		int b=sc.nextInt();
		int c=sc.nextInt();
		int d=sc.nextInt();
		int e=sc.nextInt();
		
		int f=a+b+c+d+e;
		int m=f/2;
		System.out.println(f);
		System.out.println(m);
	}

}

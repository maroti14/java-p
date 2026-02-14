package palindrom;

import java.util.Scanner;

public class Palindrom {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		int x=a;
		int n=0;
		int rev=0;
		
		while(a>0) {
			n=a%10;
			rev=(rev*10)+n;
			a=a/10;
		}
		if (x==rev){
			System.out.println("palindrom");
		}
		else {
			System.out.println("not");
		}
	}

}

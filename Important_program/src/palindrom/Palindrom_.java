package palindrom;

import java.util.Scanner;

public class Palindrom_ {

	int a;
	int rev;
	int n;
	

	void kk() {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter no");
		a=sc.nextInt();
		int x=a;
		while(a>0) {
			n=a%10;
			rev=(rev*10)+n;
			a=a/10;
		}
		if(x==rev) {
			System.out.println("palindrom");
		}
		else {
			System.out.println("not");
		}
	}
	
	public static void main(String[] args) {
		Palindrom_ a1= new Palindrom_();
		a1.kk();
	}

}

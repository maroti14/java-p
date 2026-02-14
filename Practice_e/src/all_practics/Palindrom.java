package all_practics;

import java.util.Scanner;

public class Palindrom {
	
	int a;
	int rev;
	int n;
	int x;
	
	void Pal() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Number");
		a=sc.nextInt();
		x=a;
		while(a>0) {
			n=a%10;
			rev=(rev*10)+n;
			a=a/10;
		}
		
		if(x==rev)
			System.out.println("Palindrom");
		else
			System.out.println("Not PalinDrom");
		
	}
	
	public static void main(String[] args) {
		Palindrom a1 = new Palindrom();
		a1.Pal();
	}

}

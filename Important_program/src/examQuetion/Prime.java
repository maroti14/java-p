package examQuetion;

import java.util.Scanner;

public class Prime {
	int a;
	int b;
	
	void prime() {
		for(a=1;a<=100;a++) {
			for(b=2;b<=a;b++) {
				if(a%b==0)
					break;
			}
			if(a==b) {
				System.out.println(a);
			}
		}
		
	}
	
	public static void main(String[] args) {
		Prime a1= new Prime();
		a1.prime();
	}
}


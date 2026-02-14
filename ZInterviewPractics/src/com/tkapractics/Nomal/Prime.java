package com.tkapractics.Nomal;

public class Prime {
	
	int a;
	int b;
	
	void prime100() {
		for(a=1;a<=100;a++) {
			for(b=2;b<a;b++) {
				if(a%b==0)
				break;
			}
			if(a==b)
				System.out.println(a);
				
		}
	}
	
	public static void main(String[] args) {
		Prime prime = new Prime();
		prime.prime100();
	}

}

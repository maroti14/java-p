package allprogram;

import java.util.Scanner;

public class CheckPrime {
	
	
	
	void checkPrimeNumber() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Number");
		int b = sc.nextInt();
		int count=0;
		for(int i =1;i<=b;i++) {
			if(b%i==0) {
				count++;
			}
		}
		if(count==2) {
			System.out.println("Prime number");
		}else {
			System.out.println("Not prime");
		}
	}
	
	public static void main(String[] args) {
		CheckPrime checkPrime = new CheckPrime();
		checkPrime.checkPrimeNumber();
	}

}

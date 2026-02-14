package all_practics;

import java.util.Scanner;

public class Prime2 {
	
	int a;
	int b;
	int count =0;
	
	public  void checkPrime() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Number");
		b = sc.nextInt();
		for(a=1;a<=b;a++) {
			if(b%a==0)
				count++;
		}
		if(count==2) {
			System.out.println("Prime Number");
		}else {
			System.out.println("Not Prime Number");
		}
	}
	
	
	public void prime100() {
		for(a =1;a<=100;a++) {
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
		Prime2 prime2 = new Prime2();
//		prime2.checkPrime();
		prime2.prime100();
	}
	
	
	

}

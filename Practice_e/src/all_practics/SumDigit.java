package all_practics;

import java.util.Scanner;

public class SumDigit {
	
	int n;
	int a;
	int sum=0;
	
	void SumCheck() {
		Scanner sc=new Scanner(System.in);
		System.out.println("Emter Number");
		a=sc.nextInt();
		while(a>0) {
			n=a%10;
			sum=sum+n;
			
			a=a/10;
		}
		System.out.println("Sum  - > "+sum);
	}
	public static void main(String[] args) {
		SumDigit a1= new SumDigit();
		a1.SumCheck();
	}

}

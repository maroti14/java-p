package all_practics;

import java.util.Scanner;

public class DigitProgram {
	
	int a;
	int n;
	int sum=0;
	int b;
	
	void EvenDigit() {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter Number");
		a=sc.nextInt();
		while(a>0) {
			n=a%10;
			if(n%2==0)
				sum=sum+n;
//				System.out.println(n);
			a=a/10;
		}
		System.out.println("Sum - - > "+sum );
	}
	
	void OddDigit() {
		Scanner sc =new Scanner(System.in);
		System.out.println("Enter Num");
		a=sc.nextInt();
		while(a>0) {
			n=a%10;
			if(n%2!=0)
//				System.out.println(n);
			
				sum=sum+n;
			a=a/10;
		}
		System.out.println("Sum - > "+sum);
	}
	
	public static void main(String[] args) {
		DigitProgram a1=new DigitProgram();
//		a1.EvenDigit();
//		a1.OddDigit();
	}

}

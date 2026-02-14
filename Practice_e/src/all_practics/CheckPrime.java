package all_practics;

import java.util.Scanner;

public class CheckPrime {
	
	int b;
	int count=0;
	
	boolean checkPrime() {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Nu");
		b=sc.nextInt();
		for(int i=1;i<=b;i++) {
			if(b%i==0)
				count++;
		}
		if(count==2) {
			return true;
		}
		else {
			return false;
		}
			
	}
	
	public static void main(String[] args) {
		CheckPrime a=new CheckPrime();
//		a.checkPrime();
		
		boolean aa=a.checkPrime();
		System.out.println(aa);
		
	}

}

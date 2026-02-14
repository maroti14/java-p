package hom06_06;

import java.util.Scanner;

public class Check_Prime {
	
//	int a;
	int b;
	int count=0;
	
	public boolean checkPrime() {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter no ");
		b=sc.nextInt();
		for(int a=1;a<=b;a++) {
			if(b%a==0)
				count++;
		}
		if(count==2) {
			return true;
		}else {
			return false;
		}
			
	}
	
	public static void main(String[] args) {
		Check_Prime c=new Check_Prime();
		
//		c.checkPrime();
		
		boolean a1=c.checkPrime();
		System.out.println(a1);
	}

}

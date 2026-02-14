package examQuestion;

import java.util.Scanner;

public class CountDigit {
//	int a;
	
	public static int add() {
		Scanner sc= new Scanner(System.in);
//		System.out.println("enter num");
//		int a=sc.nextInt();
		int a=123456;
		int count=0;
		while(a>0) {
			int b=a%10;
			count++;
			a=a/10;
		}
		return count;
		
	}
	public static void main(String[] args) {
		CountDigit c1=new CountDigit();
		c1.add();
		int d=c1.add();
		System.out.println("count==>"+d);
	}

}

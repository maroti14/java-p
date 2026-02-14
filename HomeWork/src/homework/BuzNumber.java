package homework;

import java.util.Scanner;

public class BuzNumber {
	int a;
	int b;
	
	void add() {
		Scanner sc= new Scanner(System.in);
		System.out.println("enter no");
//		a=sc.nextInt();
		for(int a=1;a<=100;a++) {
			if(a%7==0&&a%10==7){
				System.out.println("buz number"+a);
			}
		}
		
	}

	public static void main(String[] args) {
		BuzNumber a1=new BuzNumber();
		a1.add();
	}

}

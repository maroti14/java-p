package a_16_05;

import java.util.Scanner;

public class prim {
	public void add() {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter no: ");
		int a=sc.nextInt();
		int count=0;
		for(int b=1;b<=a;b++) {
			if(a%b==0) {
				count++;
				
			}
			
		}
		if(count==2) {
			System.out.println("prime");
			
		}else {
			System.out.println("not");
		}
		
	}

}

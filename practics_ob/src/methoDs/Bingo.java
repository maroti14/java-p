package methoDs;

import java.util.Scanner;

public class Bingo {
	public static void main(String[] args) {
		Bingo_ a1=new Bingo_();
		
		Scanner sc=new Scanner(System.in);
		System.out.println("enter");
		
		a1.a=sc.nextInt();
		while(a1.a>0) {
			a1.n=a1.a%10;
			
			if(a1.a%7!=0)
				System.out.println(a1.n);
			a1.a=a1.a/10;
			
			
				
		}
	}

}

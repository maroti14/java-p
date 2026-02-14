package palindrom;

import java.util.Scanner;

public class Bingo100 {
	int a;
	int b;
	
	void bingo() {
		Scanner sc= new Scanner(System.in);
		System.out.println("enter no");
		b=sc.nextInt();
		for(a=1;a<=b;a++) {
			if(a%7==0&&a%10==7)
				System.out.println(a);
			
				
		}
		
	}
	public static void main(String[] args) {
		Bingo100 b= new Bingo100();
		b.bingo();
	}

}

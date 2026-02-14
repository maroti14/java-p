package map_1;

import java.util.Iterator;
import java.util.Scanner;

public class Prime {
	
	public static void main(String[] args) {
		
		int count=0;
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Number");
		int b =sc.nextInt();
		for(int a=1; a<=b;a++) {
			if(b%a==0)
				count++;
		}
		if(count==2)
			System.out.println("prime Number");
		else
			System.out.println("Not Prime Number");
		
	}

}

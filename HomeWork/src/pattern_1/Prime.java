package pattern_1;

import java.util.Scanner;

public class Prime {
	
	int a;
	int b;
	int count;
	void primem() {
		Scanner sc= new Scanner(System.in);
		System.out.println("enter no ");
		b=sc.nextInt();
		for(a=1;a<=b;a++) {
			if(b%a==0)
				count++;
		}
		if(count==2) {
			System.out.println("Prime Number");
		}
			
		else {
			System.out.println("Not");
		}
			
		
	}
	
	

}

package prime_n;

import java.util.Scanner;

public class Prime_ {
	public static void main(String[] args) {
		int count =0;
		for(int i=1;i<=100;i++) {
			count++;
		}
		
		for(int j=1;j<i;j++) {
			if(i%j==0);
				count++;
			
		}
	
		if(count==2) {
			System.out.println("prim");
		}else {
			System.out.println("not");
		}
	}

}

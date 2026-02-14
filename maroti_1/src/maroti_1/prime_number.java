
package maroti_1;

import java.util.Scanner;

public class prime_number {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
			System.out.println("enter no: ");
			int a=sc.nextInt();
			int count=0;
			for (int k=1;k<=a;k++) {
				if(a%k==0)
					count++;
			}
			if(count==2) {
				System.out.println("prime number");
			}else {
				System.out.println("not prime");
			}
			
			}
	}



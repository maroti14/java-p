package wed_08_05_2024;

import java.util.Scanner;

public class sum_even {
	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		System.out.println("enter no: ");
		int a=sc.nextInt();
		int sum=0;
		while(a>0) {
			sum=a%10;
			int b=sum+sum;
			if(a%2==0)
			System.out.println(b);
			a=a/10;
			
		}
	}

}

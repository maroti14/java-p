package wed_08_05_2024;

import java.util.Scanner;

public class c {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter no: ");
		int b=sc.nextInt();
		int x=b;
		int n=0;
		int rev=0;
		while(b>0) {
			n=b/10;
			rev=(rev*10)+n;
			b=b/10;
			if(x==rev) {
				System.out.println("palindrom");
			}else{
				System.out.println("not equal");
			}
		}
	}

}

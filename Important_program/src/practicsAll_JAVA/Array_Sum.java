package practicsAll_JAVA;

import java.util.Scanner;

public class Array_Sum {
	
	int a[]=new int[5];
	int sum=0;
	
	void Accept() {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Number");
		for(int i=0;i<a.length;i++) {
			a[i]=sc.nextInt();
		}
	}
	
	void Show() {
		for(int j=0;j<a.length;j++) {
			sum=sum+a[j];
			
		}
		System.out.println("Sum -> "+sum);
	}
	public static void main(String[] args) {
		Array_Sum a=new Array_Sum();
		a.Accept();
		a.Show();
	}

}

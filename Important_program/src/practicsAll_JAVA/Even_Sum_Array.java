package practicsAll_JAVA;

import java.util.Scanner;

public class Even_Sum_Array {
	
	int a []=new int[5];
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
			if(a[j]%2==0) {
				sum=sum+a[j];
			}
			
		}
		System.out.println("Sum - >"+sum);
	}
	
	public static void main(String[] args) {
		Even_Sum_Array a=new Even_Sum_Array();
		a.Accept();
		a.Show();
	}

}

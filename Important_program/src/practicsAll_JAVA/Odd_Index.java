package practicsAll_JAVA;

import java.util.Scanner;

public class Odd_Index {
	
	int a[]=new int [5];
	
	void Accept() {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Number");
		for(int i=0;i<a.length;i++) {
			a[i]=sc.nextInt();
		}
	}
	
	void Show() {
		for(int j=0;j<a.length;j++) {
			if(j%2!=0) {
				System.out.println(j);
			}
		}
	}
	
	public static void main(String[] args) {
		Odd_Index a=new Odd_Index();
		a.Accept();
		a.Show();
	}

}

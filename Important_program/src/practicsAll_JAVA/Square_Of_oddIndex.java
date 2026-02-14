package practicsAll_JAVA;

import java.util.Scanner;

public class Square_Of_oddIndex {
	
	int a[]=new int [6];
	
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
				int b=j*j;
				System.out.println(b);
			}
		}
	}
	public static void main(String[] args) {
		Square_Of_oddIndex s=new  Square_Of_oddIndex();
		s.Accept();
		s.Show();
	}

}

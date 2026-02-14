package array;

import java.util.Scanner;

public class Odd_Number {
	int a[]=new int [4];
	
	void len() {
		Scanner sc= new Scanner(System.in);
		System.out.println("enter number");
		for(int i=0;i<a.length;i++) {
			a[i]=sc.nextInt();
		}
	}
	void Show_Odd() {
		for(int j=0;j<a.length;j++) {
			if(a[j]%2!=0)
				System.out.println(a[j]);
		}
	}
	public static void main(String[] args) {
		Odd_Number o1=new Odd_Number();
		o1.len();
		o1.Show_Odd();
	}
}

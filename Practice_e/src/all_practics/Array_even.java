package all_practics;

import java.util.Scanner;

public class Array_even {
	
	int a[]=new int[5];
	
	void Accept() {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Array");
		for(int i=0;i<a.length;i++) {
			a[i]=sc.nextInt();
		}
	}
	void show() {
		for(int j=0;j<a.length;j++) {
			if(a[j]%2==0)
				System.out.println("Even Num - - - > "+a[j]);
		}
	}
	
	public static void main(String[] args) {
		Array_even a1=new Array_even();
		a1.Accept();
		a1.show();
	}

}

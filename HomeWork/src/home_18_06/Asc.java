package home_18_06;

import java.util.Scanner;

public class Asc {
	
	int a[]=new int[5];
	
	void accept() {
		Scanner sc= new Scanner(System.in);
		System.out.println("enter no");
		for(int i=0;i<a.length;i++) {
			a[i]=sc.nextInt();
		}
	}
	
	void show() {
		for(int j=0;j<a.length;j++) {
			System.out.println(a[j]);
		}
	}
	
	void sort() {
		
	}

}

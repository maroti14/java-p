package array;

import java.util.Scanner;

public class Sort {
	
	int a[]=new int[5];
	
	void accept_Value() {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter no");
		for(int i=0;i<a.length;i++) {
			a[i]=sc.nextInt();
		}
	}
	void show() {
		for(int j=0;j<a.length;j++) {
			System.out.print(" "+a[j]);
		}
	}
	
	void sort() {
		System.out.println();
		for(int i=0;i<a.length;i++) {
			for(int j=i+1;j<a.length;j++) {
				if(a[i]>a[j]){
					int b=a[i];
					a[i]=a[j];
					a[j]=b;
					
				}
			}
			
			
		}
		System.out.println("maxnu---> "+a[a.length-1]);
	}
	
	public static void main(String[] args) {
		Sort s1=new Sort();
		s1.accept_Value();
		s1.show();
		s1.sort();
		s1.show();
	}
}

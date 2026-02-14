package array;

import java.util.Scanner;

public class Sum_min_max {
	
	int a[]=new int[5];
	
	void add() {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter ");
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
		for(int i=0;i<a.length;i++) {
			for(int j=i+1;j<a.length;j++) {
				if(a[i]<a[j]) {
					int b=a[i];
					a[i]=a[j];
					a[j]=b;
				}
			}
			System.out.println("maxnu---> "+a[a.length -1 ]);
		}
	}
	public static void main(String[] args) {
		Sum_min_max s1=new Sum_min_max();
		s1.add();
		s1.sort();
		s1.show();
	}

}

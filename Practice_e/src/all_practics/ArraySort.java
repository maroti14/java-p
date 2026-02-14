package all_practics;

import java.util.Scanner;

public class ArraySort {
	
	int a[]=new int [5];
	
	void AcceptVal() {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter Number");
		for(int i=0;i<a.length;i++) {
			a[i]=sc.nextInt();
		}
	}
	
	void show() {
		for(int j=0;j<a.length;j++) {
			System.out.println(a[j]);
		}
	}
	
	void sortData() {
		for(int i=0;i<a.length;i++) {
			for(int j=i+1;j<a.length;j++) {
				if(a[i]>a[j]) {
					int c=a[i];
					a[i]=a[j];
					a[j]=c;
				}
			}
			
		}
//		System.out.println("Min Number "+a[0]);
		System.out.println("Min Number Second == > "+a[1]);
		
	}
	
	public static void main(String[] args) {
		ArraySort a1 = new ArraySort();
		a1.AcceptVal();
		a1.sortData();
		a1.show();
	}

}

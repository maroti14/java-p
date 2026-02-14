package array;

import java.util.Scanner;

public class Sort {
	int count;
	int a[]=new int[5];
	void accept() {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter no");
		for(int i=0;i<a.length;i++) {
			a[i]=sc.nextInt();
		}
	}
	
	int show(int n[]) {
		
		for(int j=0;j<a.length;j++) {
			
			if(a[j]%2==0)
				count++;
				System.out.println("Even - > "+a[j]);
		}
		return count;
	}
	
	void makeArr(int b[]) {
		int arr[]= new int[show(b)];
		
		for (int i = 0; i < arr.length; i++) {
			
			if(b[i]%2==0) {
				
			}
			
		}
		
		
	}
	
	
//	void sort() {
//		for(int i=0;i<a.length;i++) {
//			for(int j=i+1;j<a.length;j++) {
//				if(a[i]<a[j]) {
//					int b=a[i];
//					a[i]=a[j];
//					a[j]=b;
//				}
//			}
//		}
//		System.out.println("dec-->"+a[a.length -1]);
//	}
	public static void main(String[] args) {
		Sort s1=new Sort();
		s1.accept();
//		s1.show();
//		s1.sort();
		s1.show();
	}

}

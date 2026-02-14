package home_19_06;

import java.util.Scanner;

public class EvenIndex {
	
	int a[]= {1,5,3,2,5,4,6};
//	int a[]=new int [6];
	
	void accept() {
//		Scanner sc=new Scanner(System.in);
//		System.out.println("enter no");
		for(int i=0;i<a.length;i++) {
//			a[i]=sc.nextInt();
			if(i%2==0)
				System.out.println(a[i]);
		}
	}
	public static void main(String[] args) {
		EvenIndex a1=new EvenIndex();
		a1.accept();
	}

}

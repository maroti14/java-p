package array;

import java.util.Scanner;

public class Length {
	
	int a[] = new int [10];
	void add() {
//		System.out.println("enter no");
//		Scanner sc= new Scanner(System.in);
//		int b=sc.nextInt();
		for(int i=0;i<a.length;i++) {
			if(a[i]%2==0) {
				System.out.println(a[i]);
			}
			
		}
		System.out.println(a.length);
	}
	public static void main(String[] args) {
		Length l1=new Length();
		l1.add();
	}
	
}
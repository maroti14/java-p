package array;

import java.util.Scanner;

public class Decsnding {
	
	int a[]=new int [5];
	
	void decs() {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter");
		for(int i=0;i<a.length;i++) {
			a[i]=sc.nextInt();
		}
	}
	void show() {
		for(int j=5;j>a.length;j-- ) {
			System.out.println(a[j]);
		}
	}
	public static void main(String[] args) {
		Decsnding d=new Decsnding();
		d.decs();
		d.show();
	}

}

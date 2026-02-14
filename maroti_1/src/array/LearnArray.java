package array;

import java.util.Scanner;

public class LearnArray {
	
	int a[]=new int[5];
	
	void add() {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter num");
		for(int i=0;i<a.length;i++) {
			a[i]=sc.nextInt();
		}
		
	}
	void accept() {
		for(int j=0;j<a.length;j++) {
			System.out.println(a[j]);
		}
	}
	
	
	
	public static void main(String[] args) {
		LearnArray l1=new LearnArray();
		l1.add();
		l1.accept();
	}

}

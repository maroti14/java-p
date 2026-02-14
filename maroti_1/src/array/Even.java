package array;

import java.util.Scanner;

public class Even {
	
	int a[]=new int [5];
	
	void add() {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter num");
		for(int i=0;i<a.length;i++) {
			a[i]=sc.nextInt();
		}
	}
	
	void show() {
		for(int j=0;j<a.length;j++) {
			if(a[j]%2==0)
				System.out.println(a[j]);
		}
	}
	public static void main(String[] args) {
		Even s=new Even();
		s.add();
		s.show();
	}

}

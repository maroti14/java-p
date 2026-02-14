package examQuestion;

import java.util.Scanner;

public class Sum_odd_Array {
	
	int a[]=new int[5];
	int sum=0;
	
	void add() {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter no");
		for(int i=0;i<a.length;i++) {
			a[i]=sc.nextInt();
		}
		
		
	}
	void show() {
		for(int j=0;j<a.length;j++) {
			int b=a[j]%10;	
			sum=b+b;
			if(a[j]%2!=0)
				System.out.println(sum);
			a[j]=a[j]/10;
		}
	}
	public static void main(String[] args) {
		Sum_odd_Array s1=new Sum_odd_Array();
		s1.add();
		s1.show();
	}
}

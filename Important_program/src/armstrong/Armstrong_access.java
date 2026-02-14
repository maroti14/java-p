package armstrong;

import java.util.Scanner;

public class Armstrong_access {
	
	void checkArm() {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter no");
		int n=sc.nextInt();
		int temp=n;
		int sum=0;
		int p=count(n);
		System.out.println(p);
		n=temp;
		System.out.println(n);
		while(n>0) {
			int b=n%10;
			sum=sum+power(b,p);
			n=n/10;
		}
		System.out.println(sum);
		if(sum==temp) {
			System.out.println("ams");
		}
		else {
			System.out.println("not");
		}
		
	}
	private int power(int b,int p) {	
	int product=1;
	for(int i=1;i<=p;i++) {
		product=product*b;
	}
	return product;
}
	private int count(int n) {
	int count=0;
	while(n>0) {
		count++;
		n=n/10;
	}
	return count;
}
	
}
